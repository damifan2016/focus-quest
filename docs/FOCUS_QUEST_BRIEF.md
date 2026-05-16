# Focus Quest MVP Product Brief

## Target User

Focus Quest is for people who want to complete daily work more consistently without using a heavy productivity system. The first audience is students, freelancers, remote workers, and lightweight self-management users who get distracted easily.

Their core need is simple: know what to do now, focus for a short session, and get a small positive signal after finishing.

## Core Promise

Focus Quest turns tasks into short focus challenges: choose one task, start a 25-minute session, finish it, and earn visible progress through sessions, streaks, XP, and levels.

## MVP Features

1. Task list: create tasks, view active tasks, complete tasks, and delete tasks.
2. Focus timer: default 25-minute timer with start, pause, reset, and completion recording.
3. Local persistence: tasks, completed sessions, and progress survive app restart.
4. Progress feedback: show today's sessions, streak, XP, and level.
5. Lightweight reward system: completed focus sessions grant XP.

## Non-Goals

- No account, login, or cloud sync.
- No background notification or advanced timer keep-alive in the first pass.
- No custom timer presets.
- No complex character, equipment, map, battle, or full game loop.
- No collaboration or team task management.
- No analytics charts, export, or social sharing.
- No real billing or subscription integration.

## Monetization Hypothesis

The first release should be free and useful. Monetization should not block the core habit loop.

If users use Focus Quest repeatedly, they may pay for stronger personalization and long-term feedback. Future Pro features can include themes, more levels, detailed stats, custom timer lengths, AI task breakdown, and planning suggestions.

The MVP keeps only an honest Pro placeholder to test interest. It does not include real billing.

## First Week Priorities

1. Initialize the Android project with Kotlin, Jetpack Compose, a basic theme, and a main screen.
2. Build the task list core flow: create, show, complete, and delete.
3. Implement the 25-minute focus timer with start, pause, reset, and session completion.
4. Add local persistence for tasks and completed sessions.
5. Show today's sessions, streak, XP, and level on the main screen.
6. Write and run the core QA checklist.
