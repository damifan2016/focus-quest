# App Factory Playbook

Goal: ship 3-5 small Android apps per month.

## Operating Rule

Each app should be small enough to reach Play Store internal testing in 3-7 days.

Avoid:

- Accounts
- Cloud sync
- Complex backend
- Heavy content licensing
- Regulated medical, legal, or financial advice
- Multiplayer
- Complex billing in v1

## Monthly Cadence

Week 1:

- Ship app 1.
- Validate app 2 idea.

Week 2:

- Ship app 2.
- Patch app 1 from early feedback.

Week 3:

- Ship app 3.
- Build reusable UI/components from prior apps.

Week 4:

- Ship app 4 or polish winners.
- Kill weak ideas quickly.

Optional:

- App 5 only if scope is very small or based on existing code.

## Default Team Flow

1. PM: one-page brief and 5-ticket MVP.
2. Dev: build local-first Android MVP.
3. QA: smoke test only, then device sanity check.
4. Release/Growth: icon, listing, screenshots, data safety.
5. Ship to internal testing.
6. Iterate only if there is signal.

## App Idea Filters

Green light if:

- User can understand it from one screenshot.
- Core flow is useful without login.
- It has a searchable keyword.
- MVP has fewer than 5 core features.
- Release risk is low.

Red light if:

- It needs a large content library.
- It needs complex AI costs before product-market signal.
- It needs perfect accuracy to be safe.
- It cannot be explained in one sentence.

## Reusable Stack

- Kotlin
- Jetpack Compose
- Local-first storage
- No backend by default
- Free v1
- One Pro placeholder only when it does not hurt UX

## Release Quality Bar

Minimum:

- App launches.
- Core flow works.
- No obvious crash.
- Icon exists.
- Store listing draft exists.
- Privacy/data safety answers are ready.

Do not over-QA early apps. The goal is learning velocity.
