# CI settings for this app

Jenkins reads this folder from the branch it is building, so a change applies to that branch.
The engine that runs it is private and lives on the build Mac (`~/ci`). Store keys never go here.

| Key in `ci.json` | Meaning |
|---|---|
| `checks`, `test`, `build` | Commands for each stage |
| `stages` | Stages run on `develop` (default `checks`, `test`) |
| `publish.<platform>.beta` | Publishing from `develop` |
| `publish.<platform>.production` | Publishing from `release/x.y.z` or `release/<platform>/x.y.z`, after approval |
| `production_branch` | A branch that publishes to production at once, without approval |

Optional files: `Fastfile` (own lanes), `release_notes.sh` (TestFlight notes), `whats-new.txt` (App Store text).
