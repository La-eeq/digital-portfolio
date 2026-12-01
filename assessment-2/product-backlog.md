# 3. Product Backlog — StudyFlow

> **Status:** Retrospective proposed backlog. This is not a record of a backlog actively managed during the original assessment period.

## Purpose and prioritisation

The product backlog is an ordered list of product requirements, improvements and technical work. It changes as user needs become clearer.

The proposed priorities use MoSCoW:
- **Must:** essential for the first usable version.
- **Should:** important, but the first version can operate without it.
- **Could:** useful if time and capacity allow.
- **Won't have now:** deliberately deferred.

These priorities have not been agreed with a real product owner or user group.

## Proposed prioritised backlog

| ID | Backlog item | User value | Priority | Estimate | Dependency | Target |
|---|---|---|---|---:|---|---|
| PB-01 | Register an account | Gives a student a personal account. | Must | 5 | None | MVP |
| PB-02 | Sign in and sign out | Protects personal task information. | Must | 5 | PB-01 | MVP |
| PB-03 | Create a task | Records academic work. | Must | 5 | PB-02 | MVP |
| PB-04 | View personal task list | Shows recorded work. | Must | 5 | PB-02, PB-03 | MVP |
| PB-05 | Set a due date | Supports deadline planning. | Must | 3 | PB-03 | MVP |
| PB-06 | Update task status | Shows pending and completed work. | Must | 3 | PB-03 | MVP |
| PB-07 | Assign task priority | Helps identify important work. | Should | 2 | PB-03 | Release 1 |
| PB-08 | Edit task details | Allows corrections. | Should | 3 | PB-03 | Release 1 |
| PB-09 | Delete with confirmation | Keeps the list relevant and reduces accidental removal. | Should | 2 | PB-04 | Release 1 |
| PB-10 | Search tasks | Finds tasks by title. | Could | 3 | PB-04 | Later |
| PB-11 | Filter by status or priority | Organises longer task lists. | Could | 3 | PB-04, PB-07 | Later |
| PB-12 | Calendar view | Shows deadlines by date. | Could | 5 | PB-05 | Later |
| PB-13 | Deadline reminders | Helps users remember approaching deadlines. | Could | 5 | PB-05 | Later |
| PB-14 | Recurring tasks | Supports repeated study activities. | Won't have now | 5 | PB-03 | Future |

*Story-point estimates are illustrative relative values, not actual measured effort or velocity.*

## Minimum viable product

The proposed MVP includes registration, sign-in, personal task creation and viewing, due dates, task status and server-side protection of task ownership. These features establish the core value before optional enhancements are considered.

## Proposed release outline

| Release | Intended scope | Reason |
|---|---|---|
| MVP | PB-01 to PB-06 | Establishes secure basic task management. |
| Release 1 | PB-07 to PB-09 | Improves everyday task maintenance. |
| Later | PB-10 to PB-13 | Adds convenience for larger task lists. |
| Deferred | PB-14 | Avoids adding complexity to the first version. |

No release is claimed as completed or deployed.

## Backlog refinement rules

For a future active project, each item should have a clear title and user benefit, acceptance criteria, an estimate, identified dependencies and risks, and a priority. Large items should be split into smaller work. Status should change only when actual work changes.

## Dependencies and considerations

- Registration must exist before authenticated task management.
- Authentication and authorisation must be enforced by the server, not just the interface.
- Every task must be associated with its owner.
- Viewing, editing and deleting must verify ownership.
- Search and filters must return only the signed-in user's records.
- Reminders require a reliable scheduling and notification approach, so they are deferred.

## Reflection

The backlog helped me understand the difference between listing features and ordering them by value. A product backlog is not a fixed checklist; it should be refined as the team learns more. I placed account and task functions first because they are essential to the product's purpose. Calendar and reminder features can be considered after the basic workflow.

The priorities and estimates are assumptions. They should be reviewed with intended users and adjusted using real feedback and team capacity.

## Evidence status

This backlog was prepared retrospectively. There is no evidence of a live backlog board, stakeholder prioritisation session, sprint selection or completed backlog item for the original assessment period.
