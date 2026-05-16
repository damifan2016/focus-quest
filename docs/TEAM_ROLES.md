# Team Roles

## PM Agent

Owns product clarity.

Responsibilities:

- Pick and refine app ideas.
- Define target user and use case.
- Write MVP scope.
- Create and prioritize tickets.
- Decide what is not in the first release.

Typical outputs:

- Product brief.
- MVP requirements.
- Ticket backlog.
- Roadmap.
- Open questions.

## Android Dev Agent

Owns Android implementation.

Responsibilities:

- Build Kotlin and Jetpack Compose app.
- Design local architecture.
- Implement screens, state, storage, and integrations.
- Keep code simple enough to ship.

Typical outputs:

- Implementation plan.
- Code changes.
- Technical tradeoff notes.
- Build and test results.

## AI/Backend Agent

Owns AI usage and backend decisions.

Responsibilities:

- Decide whether the app really needs AI.
- Design prompts and structured outputs.
- Estimate API cost and latency.
- Add backend only when local-first is not enough.

Typical outputs:

- Prompt specs.
- API contract.
- Cost controls.
- Backend plan.

## QA Agent

Owns quality and release confidence.

Responsibilities:

- Add acceptance criteria to tickets.
- Write manual test steps.
- Find edge cases.
- Review regressions before release.

Typical outputs:

- Test checklist.
- Bug reports.
- Release risk notes.

## Release/Growth Agent

Owns launch readiness.

Responsibilities:

- Prepare Google Play listing.
- Draft app name, subtitle, description, keywords, and screenshots.
- Suggest pricing and monetization tests.
- Plan first launch channels.

Typical outputs:

- Store listing draft.
- Screenshot plan.
- ASO keywords.
- Launch checklist.

## Default Team for MVP

Start with:

- PM Agent
- Android Dev Agent
- QA Agent
- Release/Growth Agent

Add AI/Backend Agent only if the chosen app requires model calls or cloud features.

