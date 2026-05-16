# Development Workflow

## Operating Principle

We work in small ticket batches. Each batch should move the app closer to a real Google Play release.

## Standard Loop

```mermaid
flowchart LR
  A["Idea"] --> B["PM writes MVP brief"]
  B --> C["PM creates tickets"]
  C --> D["Dev implements ticket"]
  D --> E["QA verifies"]
  E --> F["Release agent checks launch impact"]
  F --> G["Ship or iterate"]
```

## Ticket States

- Backlog: useful idea, not ready yet.
- Ready: clear enough to implement.
- In Progress: currently being built.
- Review: implemented, needs QA or product review.
- Done: accepted.
- Released: included in a shipped build.

## Batch Size

For the first app, each batch should contain 3-6 tickets.

Good first batch:

- One main user flow.
- One persistence layer.
- One polished screen.
- One basic monetization or upgrade placeholder.
- One release-readiness task.

## Definition of Ready

A ticket is Ready when it has:

- User story or outcome.
- Acceptance criteria.
- Priority.
- Owner role.
- Clear non-goals.

## Definition of Done

A ticket is Done when:

- Implementation is complete.
- App builds.
- Acceptance criteria pass.
- QA notes are addressed or explicitly deferred.
- Any user-facing copy is final enough for MVP.

## Branching

Recommended branch pattern:

- `main`: stable release-ready code.
- `dev`: integration branch.
- `feature/<ticket-id>-short-name`: individual work.

For a solo workflow, `main` plus feature branches is enough.

## Commit Style

Use concise commits tied to tickets:

```text
AS-001 Add project onboarding screen
AS-002 Implement local task storage
```

