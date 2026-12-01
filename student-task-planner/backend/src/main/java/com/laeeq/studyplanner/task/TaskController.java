package com.laeeq.studyplanner.task;

import com.laeeq.studyplanner.user.UserRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final TaskRepository tasks;
    private final UserRepository users;

    public TaskController(TaskRepository tasks, UserRepository users) {
        this.tasks = tasks; this.users = users;
    }

    public record TaskRequest(@NotBlank @Size(max=140) String title,
                              @Size(max=1000) String description,
                              LocalDate dueDate, TaskPriority priority, TaskStatus status) {}
    public record TaskResponse(Long id, String title, String description, LocalDate dueDate,
                               TaskPriority priority, TaskStatus status, LocalDateTime createdAt) {
        static TaskResponse from(StudyTask task) {
            return new TaskResponse(task.getId(), task.getTitle(), task.getDescription(),
                    task.getDueDate(), task.getPriority(), task.getStatus(), task.getCreatedAt());
        }
    }

    private Long currentUserId(String email) {
        return users.findByEmailIgnoreCase(email).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.UNAUTHORIZED)).getId();
    }

    @GetMapping
    public List<TaskResponse> list(@org.springframework.security.core.annotation.AuthenticationPrincipal
                                   org.springframework.security.core.userdetails.User principal) {
        Long userId = currentUserId(principal.getUsername());
        return tasks.findAllByUserIdOrderByDueDateAscIdDesc(userId).stream().map(TaskResponse::from).toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TaskResponse create(@Valid @RequestBody TaskRequest request,
            @org.springframework.security.core.annotation.AuthenticationPrincipal
            org.springframework.security.core.userdetails.User principal) {
        var owner = users.findByEmailIgnoreCase(principal.getUsername()).orElseThrow();
        StudyTask task = new StudyTask(request.title().trim(), request.description(),
                request.dueDate(), request.priority(), owner);
        return TaskResponse.from(tasks.save(task));
    }

    @PutMapping("/{id}")
    public TaskResponse update(@PathVariable Long id, @Valid @RequestBody TaskRequest request,
            @org.springframework.security.core.annotation.AuthenticationPrincipal
            org.springframework.security.core.userdetails.User principal) {
        Long userId = currentUserId(principal.getUsername());
        StudyTask task = tasks.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Task not found."));
        task.update(request.title().trim(), request.description(), request.dueDate(),
                request.priority() == null ? TaskPriority.MEDIUM : request.priority(),
                request.status() == null ? TaskStatus.PENDING : request.status());
        return TaskResponse.from(tasks.save(task));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id,
            @org.springframework.security.core.annotation.AuthenticationPrincipal
            org.springframework.security.core.userdetails.User principal) {
        Long userId = currentUserId(principal.getUsername());
        StudyTask task = tasks.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Task not found."));
        tasks.delete(task);
    }
}
