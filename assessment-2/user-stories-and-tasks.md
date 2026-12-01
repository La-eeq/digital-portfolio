# 2. User Stories and Tasks — StudyFlow

> **Status:** Retrospective requirements example. These stories describe proposed behaviour and do not prove that features were implemented or tested.

## Project context

StudyFlow is a proposed student task planner for recording academic work, deadlines, priorities and progress. A user story describes a feature from the user's perspective. Acceptance criteria make the expected behaviour specific enough to review.

## Proposed user stories

| ID | User story | Acceptance criteria | Priority | Estimate |
|---|---|---|---|---:|
| US-01 | As a student, I want to register an account so that I can manage my own tasks. | Required fields are validated; invalid input shows a clear message; successful registration creates an account. | High | 5 |
| US-02 | As a registered student, I want to sign in so that I can access my task list. | Valid credentials grant access; invalid credentials are rejected; protected task data is unavailable when signed out. | High | 5 |
| US-03 | As a student, I want to create a task so that I can record work I need to complete. | Title is required; whitespace-only title is rejected; valid task is saved to the user's list; failed save shows an error. | High | 5 |
| US-04 | As a student, I want to set a due date so that I can plan around deadlines. | A due date can be entered and displayed; invalid dates are handled clearly; optional-date behaviour is defined. | High | 3 |
| US-05 | As a student, I want to assign a priority so that I can identify important work. | High, Medium and Low are available; selected value is saved and displayed. | Medium | 2 |
| US-06 | As a student, I want to update task status so that I can track progress. | Pending and Completed statuses are supported; changes persist; users cannot update another user's task. | High | 3 |
| US-07 | As a student, I want to edit a task so that I can correct details when plans change. | Existing values appear in the form; valid edits save; validation errors are clear; only the owner can edit. | Medium | 3 |
| US-08 | As a student, I want to delete a task so that my list stays relevant. | Confirmation is requested; cancel leaves task unchanged; confirm deletes it; only the owner can delete. | Medium | 2 |
| US-09 | As a student, I want to view outstanding tasks so that I know what needs attention. | Personal tasks display title, due date, priority and status; empty, loading and error states are distinguishable. | High | 5 |
| US-10 | As a student, I want to search and filter tasks so that I can find work quickly. | Search by title; filter by status or priority; clear filters; show a no-results message; results remain private. | Low | 5 |

*Estimates are illustrative relative story points, not measured effort or actual team velocity.*

## Task breakdown

| Task ID | Story | Proposed task | Dependency |
|---|---|---|---|
| T-01 | US-01 | Define account fields and registration validation. | None |
| T-02 | US-01 | Design registration form and feedback states. | T-01 |
| T-03 | US-02 | Define sign-in flow and protected routes. | T-01 |
| T-04 | US-02 | Design sign-in form and error states. | T-03 |
| T-05 | US-03 | Define task fields and validation rules. | Authenticated user |
| T-06 | US-03 | Design task creation form. | T-05 |
| T-07 | US-04 | Define due-date field and validation. | T-05 |
| T-08 | US-05 | Define priority values and default. | T-05 |
| T-09 | US-06 | Define task status values and transitions. | T-05 |
| T-10 | US-07 | Design edit flow and ownership checks. | T-05 |
| T-11 | US-08 | Design delete confirmation and ownership checks. | T-05 |
| T-12 | US-09 | Design list, loading, empty and error states. | T-03, T-05 |
| T-13 | US-10 | Add search and filter controls. | T-12 |

## Example acceptance test scenarios

| Test ID | Scenario | Expected result |
|---|---|---|
| AT-01 | Submit a task with a blank title. | Validation prevents saving and explains the issue. |
| AT-02 | Submit a task with a valid title. | Task is saved and appears in the user's list. |
| AT-03 | Change Pending to Completed. | Updated status is displayed and persists. |
| AT-04 | Cancel a delete confirmation. | Task remains unchanged. |
| AT-05 | Request another user's task. | Access is denied and private data is not returned. |
| AT-06 | Search for a title with no match. | A no-results message is displayed. |

These are proposed test cases. No pass/fail result is claimed because they have not been executed.

## Reflection

Writing these stories helped me understand how to describe a system from the user's point of view instead of starting with technical instructions. Acceptance criteria make each requirement more specific and provide a basis for testing. Breaking stories into tasks also makes dependencies easier to identify.

The stories have not been confirmed with actual student users. In a real project, I would ask students about their study-planning challenges, review the stories with stakeholders and revise requirements using feedback.

## Evidence status

The stories, tasks and test scenarios are retrospective planning material. No user interviews, implementation results or executed test evidence are available for this project.
