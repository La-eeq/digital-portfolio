# 2. User Stories and Tasks — StudyFlow

## Introduction

User stories describe the functions of StudyFlow from the perspective of the people who will use it. Each story explains what a student wants to achieve and why the feature is useful. Acceptance criteria define the expected behaviour and help guide development and testing.

## User roles

- **Student:** creates an account and manages personal study tasks.
- **Visitor:** views the sign-in or registration options before accessing personal features.

## User stories and acceptance criteria

### US-01 — Register an account
**User story:** As a student, I want to register an account so that I can manage my own study tasks.

**Acceptance criteria**
- The registration form requests the required account details.
- Required fields cannot be submitted empty.
- Invalid input displays a clear validation message.
- Successful registration creates an account and provides confirmation.

**Priority:** High  
**Estimate:** 5 story points

### US-02 — Sign in
**User story:** As a registered student, I want to sign in so that I can access my personal task list.

**Acceptance criteria**
- The user can submit their registered credentials.
- Incorrect credentials are rejected with a clear message.
- Successful sign-in opens the task dashboard.
- Personal task information is protected from signed-out users.

**Priority:** High  
**Estimate:** 5 story points

### US-03 — Create a task
**User story:** As a student, I want to create a study task so that I can record work I need to complete.

**Acceptance criteria**
- The user can enter a task title.
- A blank or whitespace-only title is rejected.
- A description can be added where required.
- A valid task is saved and appears in the user's task list.
- A failed save displays an appropriate error message.

**Priority:** High  
**Estimate:** 5 story points

### US-04 — Set a due date
**User story:** As a student, I want to set a due date so that I can plan around academic deadlines.

**Acceptance criteria**
- A due date can be selected for a task.
- The selected date is displayed with the task.
- Invalid date input is handled clearly.
- Tasks without a due date are displayed consistently.

**Priority:** High  
**Estimate:** 3 story points

### US-05 — Assign priority
**User story:** As a student, I want to assign a priority so that I can identify important work.

**Acceptance criteria**
- The user can choose High, Medium or Low.
- The selected priority is saved with the task.
- Priority is visible in the task list.

**Priority:** Medium  
**Estimate:** 2 story points

### US-06 — Update task status
**User story:** As a student, I want to update a task's status so that I can track my progress.

**Acceptance criteria**
- Tasks support Pending and Completed statuses.
- The user can change the status.
- The updated status is displayed after saving.
- Only the task owner can update the task.

**Priority:** High  
**Estimate:** 3 story points

### US-07 — Edit a task
**User story:** As a student, I want to edit a task so that I can correct details when my plans change.

**Acceptance criteria**
- The user can open an existing task for editing.
- Existing task details are displayed in the form.
- Valid changes are saved.
- Validation errors are explained clearly.
- Only the task owner can edit the task.

**Priority:** Medium  
**Estimate:** 3 story points

### US-08 — Delete a task
**User story:** As a student, I want to delete a task I no longer need so that my task list stays relevant.

**Acceptance criteria**
- The user can select a task for deletion.
- A confirmation step helps prevent accidental deletion.
- Confirming removes the task from the list.
- Cancelling leaves the task unchanged.
- Only the task owner can delete the task.

**Priority:** Medium  
**Estimate:** 2 story points

### US-09 — View outstanding tasks
**User story:** As a student, I want to view my outstanding tasks so that I know what still needs attention.

**Acceptance criteria**
- The task list displays the user's tasks.
- Each task shows its title, due date where available, priority and status.
- Pending and completed tasks are distinguishable.
- An empty-state message appears when no tasks exist.
- Loading and error states are clear.

**Priority:** High  
**Estimate:** 5 story points

### US-10 — Search and filter tasks
**User story:** As a student, I want to search and filter tasks so that I can find relevant work quickly.

**Acceptance criteria**
- The user can search by task title.
- Tasks can be filtered by status or priority.
- Search and filters can be cleared.
- A no-results message appears when no tasks match.
- Results are limited to the signed-in user's tasks.

**Priority:** Low  
**Estimate:** 5 story points

*Story-point estimates are relative planning estimates.*

## Task breakdown

| Task ID | Related story | Development task | Dependency |
|---|---|---|---|
| T-01 | US-01 | Define account fields and registration validation. | None |
| T-02 | US-01 | Design registration form and feedback states. | T-01 |
| T-03 | US-02 | Define sign-in flow and protected routes. | T-01 |
| T-04 | US-02 | Design sign-in form and error states. | T-03 |
| T-05 | US-03 | Define task fields and validation rules. | Authentication |
| T-06 | US-03 | Design task creation form. | T-05 |
| T-07 | US-04 | Add due-date field and validation. | T-05 |
| T-08 | US-05 | Define priority values and default. | T-05 |
| T-09 | US-06 | Define task status values and transitions. | T-05 |
| T-10 | US-07 | Design task edit flow and ownership checks. | T-05 |
| T-11 | US-08 | Design delete confirmation and ownership checks. | T-05 |
| T-12 | US-09 | Design task list, loading, empty and error states. | T-03, T-05 |
| T-13 | US-10 | Add search and filter controls. | T-12 |

## Example acceptance test scenarios

| Test ID | Scenario | Expected result |
|---|---|---|
| AT-01 | Submit a task with a blank title. | Validation prevents saving and explains the issue. |
| AT-02 | Submit a task with a valid title. | The task appears in the user's task list. |
| AT-03 | Change a task from Pending to Completed. | The updated status is displayed. |
| AT-04 | Cancel a delete confirmation. | The task remains unchanged. |
| AT-05 | Request another user's task. | Access is denied. |
| AT-06 | Search for a title with no match. | A no-results message is displayed. |

## Reflection

Writing user stories helped me understand how to describe requirements from the user's point of view. The acceptance criteria make each story clearer and help explain what the system should do. Breaking stories into smaller tasks also makes the work easier to organise and shows which tasks depend on others.

I also learned that requirements should be reviewed as the product develops. Feedback from students would help determine whether the features are useful and whether any important requirements have been missed.
