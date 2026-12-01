# 4. Sprint Backlog — StudyFlow

## Sprint 1 overview

| Item | Sprint plan |
|---|---|
| Sprint duration | One week |
| Sprint goal | Prepare the basic account and task-creation workflow. |
| Selected backlog items | PB-01 Registration, PB-02 Authentication, PB-03 Task creation |
| Intended outcome | A defined workflow with requirements, interface plans and acceptance checks. |

## Sprint goal

The goal of this sprint is to establish the foundation for a student to register, sign in and create a personal study task. These features form the starting point of the StudyFlow experience.

## Selected backlog items

| Backlog ID | Item | Reason for selection |
|---|---|---|
| PB-01 | Register an account | Establishes a personal user account. |
| PB-02 | Sign in and sign out | Provides controlled access to personal information. |
| PB-03 | Create a task | Introduces the main task-management function. |

## Sprint task breakdown

| Task ID | Work item | Backlog item | Estimate (hours) | Dependency |
|---|---|---|---:|---|
| SB-01 | Confirm registration and sign-in requirements. | PB-01, PB-02 | 2 | None |
| SB-02 | Define account fields and validation rules. | PB-01 | 2 | SB-01 |
| SB-03 | Plan registration and sign-in screens. | PB-01, PB-02 | 3 | SB-01 |
| SB-04 | Define authentication and session handling. | PB-02 | 3 | SB-02 |
| SB-05 | Define task fields and ownership rules. | PB-03 | 2 | SB-04 |
| SB-06 | Plan the task form and feedback states. | PB-03 | 2 | SB-05 |
| SB-07 | Prepare acceptance test scenarios. | PB-01 to PB-03 | 2 | SB-02, SB-05 |
|  | **Estimated effort** |  | **16 hours** |  |

## Planned workflow

1. Review the selected user stories and acceptance criteria.
2. Confirm the data required for accounts and tasks.
3. Plan the registration, sign-in and task-entry screens.
4. Identify authentication and task-ownership requirements.
5. Prepare acceptance test scenarios.
6. Review the planned work against the sprint goal.

## Acceptance checks

| Check | Expected outcome |
|---|---|
| A required registration field is blank. | The form identifies the field that needs attention. |
| Incorrect sign-in details are entered. | Access is denied and a clear message is shown. |
| A user is not authenticated. | Protected task information is unavailable. |
| A valid task title is submitted. | The task is associated with the signed-in user. |
| A user requests another user's task. | Access is denied. |

## Definition of done

The selected work is ready for review when:
- Requirements and acceptance criteria are clear.
- Account and task fields are documented.
- Interface plans include normal and error states.
- Authentication and ownership rules are defined.
- Acceptance test scenarios are prepared.
- Relevant decisions are documented.

## Risks and responses

| Risk | Possible impact | Response |
|---|---|---|
| Incomplete registration requirements | Rework may be needed. | Confirm required fields and validation early. |
| Authentication only in the interface | Personal data may be exposed. | Enforce authentication and authorisation in the API. |
| Task ownership is overlooked | Users may access other users' data. | Apply ownership checks to every task operation. |
| Sprint scope is too large | The goal may not be achievable. | Keep the sprint focused on the core workflow. |
| Error states are ignored | Users may not understand failed actions. | Include validation, loading and error states in the design. |

## Sprint review and retrospective

At the sprint review, the work should be compared with the sprint goal and acceptance criteria. The retrospective should identify what worked well, what could be improved and actions for the next sprint. The outcomes should be recorded in the Agile logbook.

## Reflection

Preparing the sprint backlog helped me understand how a broad product backlog becomes a focused plan for a short development cycle. The sprint goal gives the work direction, while the task breakdown makes the required activities easier to manage. I also learned that dependencies and acceptance checks should be considered before work begins.

The estimates provide a starting point for planning and can be adjusted as the work becomes clearer.
