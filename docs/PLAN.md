# core plan

Last updated: 2026-12-04 (Asia/Kolkata)

| Work | Status | Evidence / next action |
|---|---|---|
| Independent repository layout and build/CI scaffolding | Implemented; local checks passed | Workspace verify and isolated-copy verify passed using cached public dependencies; no internal parent/platform source required. No tests are currently defined for this small library. |
| Registry/release configuration | Pending | Configure the artifact registry and credentials before publishing. Use fixed versions for tagged releases. |
| Runtime verification | Not applicable: this is a build POM/library | Do not equate unit tests or Compose validation with live operation. |

For the complete local integration ledger, read `../platform/docs/PROJECT_PLAN.md` from a checkout of the surrounding workspace. This repository can be reviewed/built without that workspace; keep this local plan current after each coherent change.

2026-12-04: Repository layout/build/instructions and local verification completed under integration task M-01. Six local Git repositories initialized on main; no remote or commits created. Workspace verify and isolated-copy verify passed using cached public dependencies; no internal parent/platform source required. No tests are currently defined for this small library. Next: configure/authorize registry delivery, and perform applicable live checks.

2026-12-04 R-09: Public source publication to `RaabadiNCode/core` is authorized. Current source/exclusions are being reviewed and staged; browser GitHub sign-in is required. No remote publication or commit claimed yet. Maven/package/image registry publishing remains separate.

2026-12-04 R-09: GitHub repository `RaabadiNCode/core` was created and verified Public in the organization UI. The reviewed initial source is staged; initial commit, origin link and main push are being completed. No Maven packages or container images published.

2026-12-04 R-09: Initial source committed on `main` with GitHub noreply metadata and `origin` linked to `https://github.com/RaabadiNCode/core.git`. The public repository exists. Source push is blocked: the native Git push probe failed with `getaddrinfo() thread failed to start` before reaching GitHub. No source upload, remote workflow run, Maven package or image publication is claimed. Next: run ordinary `git push -u origin main` from a network-enabled terminal for each repository, then verify remote HEAD/upstream and update this plan.
