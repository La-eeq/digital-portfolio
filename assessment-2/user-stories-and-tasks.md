# 2. User Stories and Tasks

<small>**Status: Proposed requirements created retrospectively.** These examples describe what the proposed application could do. They are not records of features that were developed.</small>

## Project context

The Student Task and Study Planner is a proposed web application for students. Its intended purpose is to help users organise academic tasks, deadlines and progress.

## Proposed user stories

| ID | User story | Acceptance criteria | Priority |
|---|---|---|---|
| US-01 | As a student, I want to create a study task so that I can remember work I need to complete. | A user can enter a task title; the system validates that the title is not empty; a valid task can be saved. | High |
| US-02 | As a student, I want to set a due date so that I can plan when work must be finished. | A task can have a due date; the date is displayed with the task; invalid or missing dates are handled clearly. | High |
| US-03 | As a student, I want to assign a priority to a task so that I can identify important work. | A task can be marked High, Medium or Low; the selected priority is visible in the task list. | Medium |
| US-04 | As a student, I want to update a task's status so that I can track my progress. | A task can be marked Pending or Completed; the updated status remains visible after saving. | High |
| US-05 | As a student, I want to edit or delete a task so that I can keep my task list accurate. | A user can update task details; a delete action asks for confirmation before removing a task. | Medium |
| US-06 | As a student, I want to view my outstanding tasks so that I can see what still needs attention. | The task list displays pending tasks and their due dates; an empty state appears when there are no pending tasks. | Medium |

## Example task breakdown

The following tasks are proposed development steps for the stories above.

| Task ID | Related story | Proposed task | Status |
|---|---|---|---|
| T-01 | US-01 | Design a form for entering a task title and description. | Not started |
| T-02 | US-01 | Define how a valid task will be saved. | Not started |
| T-03 | US-02 | Add a due-date field and date validation. | Not started |
| T-04 | US-03 | Add High, Medium and Low priority options. | Not started |
| T-05 | US-04 | Add a Pending/Completed status control. | Not started |
| T-06 | US-05 | Design edit and delete actions, including delete confirmation. | Not started |
| T-07 | US-06 | Design a list view for pending tasks. | Not started |

## How acceptance criteria help

Acceptance criteria make a user story easier to understand and check. For example, US-01 should not be considered complete simply because a form is visible. The task title should be validated and a valid task should be saved successfully. These checks are proposed; they have not been tested in a working application.

## Reflection

I understand that user stories describe a feature from the user's point of view and explain why it is useful. Breaking a story into smaller tasks can make the work easier to estimate, assign and track.

I have not implemented or tested these stories. In a real project, I would confirm the requirements with users, review the acceptance criteria with the team, and update each task's status based on actual progress.

## Evidence

No application screenshots, test results or development commits exist for these proposed stories.