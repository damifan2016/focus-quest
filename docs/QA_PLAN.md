# Focus Quest QA Plan

## Scope

This QA plan covers:

- APP-003: Task List
- APP-004: Focus Timer
- APP-005: Local Persistence
- APP-007: Progress UI

The goal is to verify the core loop: create a task, run a focus session, record progress, and keep data after restart.

## Test Environment

- Platform: Android
- Build type: Debug or Internal Test
- Recommended devices:
  - Small Android phone or emulator
  - Regular Android phone or emulator

Before first-run tests, clear app data to verify empty state behavior.

## General Pass Criteria

- App does not crash, black screen, or get stuck.
- Main actions provide visible feedback.
- UI updates after data changes.
- Persisted data remains after closing and reopening the app.
- Small screens remain readable, scrollable, and tappable.

## APP-003: Task List

Acceptance checklist:

- [ ] User can create a new task.
- [ ] Created task appears in the active task list.
- [ ] User can mark a task complete.
- [ ] Completed task no longer behaves like an active task.
- [ ] User can delete a task.
- [ ] Deleted task disappears.
- [ ] Empty state is clear.
- [ ] Empty or whitespace-only task names are not created.
- [ ] Task operations do not crash.

Manual tests:

1. Clear app data and launch the app. Verify the empty state is visible and the create task entry is usable.
2. Create `Write launch notes`. Verify it appears in the task list.
3. Create two more tasks. Verify each task has complete and delete actions.
4. Try creating an empty task and a whitespace-only task. Verify neither is added.
5. Complete a task. Verify it leaves the active task list or has a clear completed state.
6. Delete a task. Verify it disappears and the empty state returns if it was the final task.

## APP-004: Focus Timer

Acceptance checklist:

- [ ] Timer defaults to 25:00.
- [ ] User can start the timer.
- [ ] Running timer decrements.
- [ ] User can pause the timer.
- [ ] Paused timer stops decrementing.
- [ ] User can resume from paused time.
- [ ] User can reset to 25:00.
- [ ] Completion records one session.
- [ ] Completion is not recorded more than once for the same session.
- [ ] Button states are clear.

Manual tests:

1. Launch the app and verify the timer starts at 25:00.
2. Tap Start and wait 3-5 seconds. Verify the timer decrements.
3. Tap Pause, wait 3-5 seconds, and verify the displayed time stays unchanged.
4. Resume the timer and verify it continues from the paused time.
5. Reset the timer and verify it returns to 25:00 without recording a session.
6. Let or simulate the timer reaching 0. Verify one completed session is recorded and progress updates.

## APP-005: Local Persistence

Acceptance checklist:

- [ ] Created tasks remain after app restart.
- [ ] Completed task state remains after app restart.
- [ ] Deleted tasks do not reappear after app restart.
- [ ] Completed sessions remain after app restart.
- [ ] Progress UI restores from persisted session data.
- [ ] Empty database startup does not crash.
- [ ] Clearing app data returns to a clean initial state.

Manual tests:

1. Clear app data and launch. Verify empty task state and zero progress.
2. Create `Plan MVP test cases`, fully close the app, and relaunch. Verify the task remains.
3. Complete a task, relaunch, and verify it does not return as active.
4. Delete `Temporary task`, relaunch, and verify it does not reappear.
5. Complete one focus session, record progress values, relaunch, and verify values match.
6. Restart the app multiple times and verify no duplicated tasks or sessions.

## APP-007: Progress UI

Acceptance checklist:

- [ ] Main screen shows a progress section.
- [ ] Progress section shows today's sessions.
- [ ] Progress section shows streak.
- [ ] Progress section shows XP or level.
- [ ] Completing a session updates today's sessions.
- [ ] Completing a session updates XP or level.
- [ ] Completing a session updates streak clearly.
- [ ] Initial values are clear and not misleading.
- [ ] Small-screen layout is readable.

Manual tests:

1. Clear app data and verify progress starts at 0 sessions, 0 streak, and initial XP/level.
2. Complete one session and verify today's sessions increases by 1.
3. Verify XP or level updates according to MVP rules.
4. Verify streak shows a reasonable positive value after first completion.
5. Test on a small screen and verify progress, task list, and timer are all reachable.

## End-to-End Regression

1. Clear app data.
2. Launch app.
3. Verify empty task state.
4. Create `Finish first focus session`.
5. Start the 25-minute timer.
6. Pause the timer.
7. Resume the timer.
8. Complete the timer.
9. Mark the task complete.
10. Verify progress updates.
11. Fully close and reopen the app.
12. Verify task state and progress remain correct.

Pass threshold before MVP release:

- APP-003, APP-004, and APP-005 P0 checks pass.
- APP-007 progress display, session update, and small-screen layout pass.
- End-to-end regression passes at least once.
- No unresolved Critical or High bugs remain.
