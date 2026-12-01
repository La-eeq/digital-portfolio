package com.laeeq.studyplanner.task;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface TaskRepository extends JpaRepository<StudyTask, Long> {
    List<StudyTask> findAllByUserIdOrderByDueDateAscIdDesc(Long userId);
    Optional<StudyTask> findByIdAndUserId(Long id, Long userId);
}
