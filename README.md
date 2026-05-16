# Android App Build Room

This workspace is the operating system for building and releasing an Android app with an AI-assisted team.

The app idea is still open, but the first recommended direction is:

> A high-frequency Android utility with light AI or game-like retention, built quickly, shipped to Google Play, and improved through small ticket batches.

The team setup uses tickets, agent roles, and release checklists so we can move like a small product team instead of a single scattered chat.

## Team Roles

- PM Agent: product direction, scope, roadmap, ticket writing.
- Android Dev Agent: Kotlin, Jetpack Compose, local storage, app architecture.
- AI/Backend Agent: prompts, API integration, backend needs, cost controls.
- QA Agent: acceptance criteria, test cases, regression checks.
- Release/Growth Agent: Play Store listing, ASO, screenshots, pricing, launch plan.

## Workflow

1. Choose the first app idea.
2. PM Agent creates the MVP spec and ticket backlog.
3. Android Dev Agent implements tickets.
4. QA Agent reviews behavior and test coverage.
5. Release/Growth Agent prepares Google Play assets and launch checklist.
6. We ship a small version, then iterate from analytics and reviews.

## Current Docs

- [Team roles](./docs/TEAM_ROLES.md)
- [Development workflow](./docs/DEV_WORKFLOW.md)
- [Ticket system](./docs/TICKET_SYSTEM.md)
- [First app decision framework](./docs/FIRST_APP_IDEAS.md)
- [Release checklist](./docs/RELEASE_CHECKLIST.md)
- [Focus Quest backlog](./docs/BACKLOG_FOCUS_QUEST.md)
- [QA status](./docs/QA_STATUS.md)
- [Play Store draft](./docs/PLAY_STORE_DRAFT.md)
- [Play Store release prep](./docs/PLAY_STORE_RELEASE_PREP.md)
- [Release signing](./docs/RELEASE_SIGNING.md)
- [App factory playbook](./docs/APP_FACTORY_PLAYBOOK.md)

## QA Command

```bash
scripts/qa_check.sh
```
