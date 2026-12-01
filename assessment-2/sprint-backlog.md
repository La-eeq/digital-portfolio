# 4. Sprint Backlog — StudyFlow

> **Status:** Illustrative sprint plan prepared retrospectively. This sprint was not conducted. Tasks and estimates below are proposed planning details, not actual progress or results.

## Sprint 1 overview

| Item | Proposed plan |
|---|---|
| Duration | One week (suggested) |
| Sprint goal | Define and prepare the basic authenticated task-creation workflow. |
| Selected backlog items | PB-01 registration, PB-02 authentication, PB-03 task creation |
| Intended outcome | A documented workflow ready for implementation. |
| Actual status | Not run |

## Sprint goal

Prepare the foundation for a student to register, sign in and create a personal study task. These functions support the central purpose of StudyFlow.

## Proposed task breakdown

| Task ID | Work item | Backlog item | Estimate (hours) | Dependency |
|---|---|---|---:|---|
| SB-01 | Confirm registration and sign-in requirements. | PB-01, PB-02 | 2 | None |
| SB-02 | Define account fields and validation rules. | PB-01 | 2 | SB-01 |
| SB-03 | Sketch registration and sign-in screens. | PB-01, PB-02 | 3 | SB-01 |
| SB-04 | Define authentication and session handling. | PB-02 | 3 | SB-02 |
| SB-05 | Define task fields and ownership rules. | PB-03 | 2 | SB-04 |
| SB-06 | Sketch task form and feedback states. | PB-03 | 2 | SB-05 |
| SB-07 | Write acceptance test scenarios. | PB-01 to PB-03 | 2 | SB-02, SB-05 |
|  | **Illustrative total** |  | **16 hours** |  |

The hour estimates are planning assumptions, not actual time records.

## Proposed workflow

1. Clarify the selected user stories and acceptance criteria.
2. Confirm the account and task data fields.
3. Sketch registration, sign-in and task-entry screens.
4. Identify security and task-ownership requirements.
5. Prepare test scenarios before implementation.
6. Review the planned outcome against the sprint goal.

## Proposed acceptance checks

| Check | Expected outcome |
|---|---|
| Required registration field is blank | Form explains what must be corrected. |
| Incorrect sign-in details are submitted | Access is denied and a clear message appears. |
| User is not authenticated | Protected task data is not accessible. |
| Valid task title is submitted | Task is associated with the signed-in user. |
| User requests another user's task | Server denies access. |

These checks have not been executed.

## Definition of done for the planned work

The planning deliverable could be ready for review when selected stories and criteria are clear, account and task fields are documented, screen sketches cover normal and error states, ownership rules are documented, and test scenarios are prepared. This does not mean the sprint was completed.

## Risks and responses

| Risk | Impact | Proposed response |
|---|---|---|
| Incomplete registration requirements | Rework | Confirm fields and validation first. |
| Authentication only on front end | Private data exposure | Enforce authentication and authorisation in the API. |
| Task ownership overlooked | Cross-user access | Check ownership for every task operation. |
| Sprint scope too large | Work exceeds capacity | Reduce scope to the smallest valuable workflow. |
| Error states ignored | Users cannot understand failures | Plan loading, empty, validation and server-error states. |

## Review and retrospective plan

If this sprint were run, the review would demonstrate existing work against the acceptance criteria. The retrospective would identify what helped, what caused difficulty and one or two improvements for the next sprint. No review or retrospective meeting is claimed because the sprint did not take place.

## Reflection

Preparing this sprint backlog helped me understand that it is more specific than the product backlog. It selects a manageable amount of work and breaks it into actionable tasks linked to a sprint goal. Dependencies and acceptance checks make the plan easier to follow.

Estimates are planning tools, not promises. A real sprint should reflect the capacity of the person or team and should be adjusted when new information becomes available.

## Evidence status

No sprint dates, daily progress, completed tasks, velocity, review notes or sprint outcomes are available. This is an illustrative plan only.
