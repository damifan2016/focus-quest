# Focus Quest Backlog

This backlog assumes the first Android app is Focus Quest: a focus timer and task list with light progression.

## Milestone 0: Product Setup

### APP-001: Define MVP Product Brief

Owner: PM

Priority: P0

User story:

As the maker, I want a clear MVP brief so that the team builds a focused first release.

Scope:

- Define target user.
- Define core promise.
- Define MVP feature list.
- Define non-goals.
- Define monetization hypothesis.

Non-goals:

- Full market research.
- Store listing copy.

Acceptance criteria:

- [ ] Product brief fits on one page.
- [ ] MVP has no more than 5 core features.
- [ ] Non-goals are explicit.

### APP-002: Create Android Project

Owner: Android Dev

Priority: P0

User story:

As the maker, I want a clean Android project so that we can start building the app.

Scope:

- Create Kotlin Android project.
- Use Jetpack Compose.
- Add basic app theme.
- Add navigation shell.

Non-goals:

- Backend.
- Login.
- Payments.

Acceptance criteria:

- [ ] Project builds locally.
- [ ] Main activity renders a Compose screen.
- [ ] App has initial package name and version.

## Milestone 1: Core Flow

### APP-003: Task List

Owner: Android Dev

Priority: P0

User story:

As a user, I want to create focus tasks so that I know what I am working on.

Scope:

- Add task create flow.
- Show active task list.
- Allow complete and delete.

Non-goals:

- Cloud sync.
- Collaboration.

Acceptance criteria:

- [ ] User can create a task.
- [ ] User can mark a task complete.
- [ ] User can delete a task.
- [ ] Empty state is clear.

### APP-004: Focus Timer

Owner: Android Dev

Priority: P0

User story:

As a user, I want a simple focus timer so that I can work in short sessions.

Scope:

- 25-minute default timer.
- Start, pause, reset.
- Session completion event.

Non-goals:

- Custom timer presets.
- Background notification handling in first pass.

Acceptance criteria:

- [ ] Timer starts.
- [ ] Timer pauses.
- [ ] Timer resets.
- [ ] Completion is recorded.

### APP-005: Local Persistence

Owner: Android Dev

Priority: P0

User story:

As a user, I want my tasks and session history to stay after closing the app.

Scope:

- Persist tasks.
- Persist completed sessions.
- Restore app state on launch.

Non-goals:

- Account sync.
- Export.

Acceptance criteria:

- [ ] Tasks survive app restart.
- [ ] Completed sessions survive app restart.
- [ ] No crash on empty database.

## Milestone 2: Retention

### APP-006: Progression System

Owner: PM

Priority: P1

User story:

As a user, I want visible progress so that focus sessions feel rewarding.

Scope:

- Define XP rules.
- Define level names.
- Define streak behavior.

Non-goals:

- Complex character system.
- Store purchases.

Acceptance criteria:

- [ ] Completing a session grants XP.
- [ ] XP maps to levels.
- [ ] Streak is easy to understand.

### APP-007: Progress UI

Owner: Android Dev

Priority: P1

User story:

As a user, I want to see my focus progress so that I feel momentum.

Scope:

- Show today's sessions.
- Show streak.
- Show level or XP.

Non-goals:

- Charts.
- Social sharing.

Acceptance criteria:

- [ ] Progress section is visible on main screen.
- [ ] Values update after a completed session.
- [ ] Layout works on small screens.

## Milestone 3: Quality and Release

### APP-008: QA Core Flow

Owner: QA

Priority: P0

User story:

As the maker, I want the core flow tested so that the first build is stable.

Scope:

- Test task creation.
- Test timer controls.
- Test persistence.
- Test app restart.

Acceptance criteria:

- [ ] QA checklist is written.
- [ ] Critical bugs are filed.
- [ ] Core flow passes before release.

### APP-009: Store Listing Draft

Owner: Release Growth

Priority: P1

User story:

As the maker, I want a draft Play Store listing so that release work can start early.

Scope:

- App name candidates.
- Short description.
- Full description.
- Screenshot plan.
- Keyword list.

Acceptance criteria:

- [ ] Listing draft exists.
- [ ] Screenshot list maps to actual app screens.
- [ ] Monetization claim is accurate.

### APP-010: Monetization Placeholder

Owner: Android Dev

Priority: P2

User story:

As the maker, I want a clean place for future Pro features so that monetization can be added without redesigning the app.

Scope:

- Add locked Pro area or settings row.
- Explain future Pro features briefly.

Non-goals:

- Real billing integration.
- Subscription screen.

Acceptance criteria:

- [ ] Placeholder does not block free usage.
- [ ] Copy is honest.
- [ ] UI can be removed or expanded later.

