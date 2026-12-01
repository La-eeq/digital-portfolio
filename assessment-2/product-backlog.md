# 3. Product Backlog — StudyFlow

## Purpose

The product backlog is an organised and prioritised list of features, improvements and technical requirements for StudyFlow. It helps keep development focused on the functions that provide the greatest value to students.

## Prioritisation approach

The MoSCoW method is used to group requirements:

- **Must have:** essential for the first usable version.
- **Should have:** important, but not essential to the first version.
- **Could have:** useful enhancements if time and capacity allow.
- **Won't have now:** features intentionally deferred.

## Prioritised product backlog

| ID | Backlog item | User value | Priority | Estimate | Dependency | Target release |
|---|---|---|---|---:|---|---|
| PB-01 | Register an account | Gives each student a personal account. | Must | 5 | None | MVP |
| PB-02 | Sign in and sign out | Protects access to personal task information. | Must | 5 | PB-01 | MVP |
| PB-03 | Create a task | Allows students to record academic work. | Must | 5 | PB-02 | MVP |
| PB-04 | View personal task list | Shows the tasks recorded by the student. | Must | 5 | PB-02, PB-03 | MVP |
| PB-05 | Set a due date | Supports planning around deadlines. | Must | 3 | PB-03 | MVP |
| PB-06 | Update task status | Shows pending and completed work. | Must | 3 | PB-03 | MVP |
| PB-07 | Assign task priority | Helps students identify important work. | Should | 2 | PB-03 | Release 1 |
| PB-08 | Edit task details | Allows students to correct task information. | Should | 3 | PB-03 | Release 1 |
| PB-09 | Delete task with confirmation | Keeps the task list relevant. | Should | 2 | PB-04 | Release 1 |
| PB-10 | Search tasks | Helps users find tasks by title. | Could | 3 | PB-04 | Later |
| PB-11 | Filter by status or priority | Helps organise larger task lists. | Could | 3 | PB-04, PB-07 | Later |
| PB-12 | Calendar view | Displays deadlines by date. | Could | 5 | PB-05 | Later |
| PB-13 | Deadline reminders | Helps students remember approaching deadlines. | Could | 5 | PB-05 | Later |
| PB-14 | Recurring tasks | Supports repeated study activities. | Won't have now | 5 | PB-03 | Future |

*Story-point estimates are relative planning estimates and can be refined as requirements become clearer.*

## Minimum viable product

The MVP focuses on the essential StudyFlow experience:
1. Register and sign in.
2. Create and view personal tasks.
3. Set due dates.
4. Update task status.
5. Protect task information through authentication and ownership checks.

This provides the foundation for task management before optional features are introduced.

## Release outline

| Release | Included items | Purpose |
|---|---|---|
| MVP | PB-01 to PB-06 | Establish basic personal task management. |
| Release 1 | PB-07 to PB-09 | Improve everyday task organisation. |
| Later release | PB-10 to PB-13 | Add convenience and planning enhancements. |
| Deferred | PB-14 | Keep the first versions focused. |

## Backlog refinement

Backlog items should be reviewed regularly to ensure that:
- Each item has a clear title and user benefit.
- Acceptance criteria explain the expected result.
- Priorities reflect product value.
- Estimates are reviewed as more information becomes available.
- Dependencies and risks are understood.
- Large items are divided into smaller tasks.
- New requirements are added in a controlled way.

## Dependencies and technical considerations

- Registration is required before personal task management.
- Authentication and authorisation should be enforced by the server.
- Each task must be linked to its owner.
- Viewing, editing and deleting tasks must verify ownership.
- Search and filtering must return only the signed-in user's records.
- Reminder functionality requires a reliable scheduling and notification approach.

## Reflection

Creating the product backlog helped me understand how Agile teams organise work according to value and priority. The MoSCoW method makes it easier to distinguish essential features from enhancements. I placed registration, sign-in and core task management first because they support the main purpose of StudyFlow.

I also learned that the backlog should remain flexible. As users provide feedback and requirements become clearer, priorities and estimates may need to change.
