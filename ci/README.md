# Personal website: branches, Jenkins and publishing

Read this before pushing, merging or releasing. The settings are in [`ci.json`](ci.json), next to this file.

Jenkins runs on the build Mac (<http://127.0.0.1:8080>) and checks GitHub every minute. It only works while that Mac is on and Jenkins is running (`brew services run jenkins-lts`). The pipeline engine is in `~/ci` on the same machine. GitHub Actions is not used.

## What each branch does

| Branch you push | What Jenkins does |
|---|---|
| `main` | Checks, tests and build, then **production at once, with no approval**: Cloud Run and Firebase Hosting |
| Any other branch, and pull requests | Nothing |

## Making a change

1. Branch from `main`: `git switch main && git pull && git switch -c feature/<name>`.
2. Run the checks on your machine: `./gradlew ktlintCheck test`.
3. Push the branch and open a pull request into `main`. Nothing runs on the pull request.
4. Merging it **deploys production**.

## Jenkins

Stages: Checkout, Plan, Checks, Test, Build, then Beta, Production, or Ready for release, Approve and Release.
A failed check or test means nothing is published.

To run by hand, open the `personal-website` job and choose **Build with Parameters**:

| Parameter | Meaning |
|---|---|
| `BRANCH` | Branch to run |
| `PUBLISH` | Off: CI only. On: publish what the branch allows |
| `FULL` | Run checks, tests and build |

## fastlane

Not used here. The publish commands in `ci.json` run directly.

## Running it from a terminal (build Mac, from the repository root)

```bash
bash ~/ci/scripts/ci.sh checks personal-website
bash ~/ci/scripts/ci.sh test personal-website
DRY_RUN=1 bash ~/ci/scripts/publish.sh run personal-website web production
```

`DRY_RUN=1` only prints what would run. Without it the command **publishes**.

## Changing the settings

Edit `ci.json` and push. Jenkins reads it from the branch it is building, so a change on `develop` does not affect a release branch until it is merged there.

| Key | Meaning |
|---|---|
| `checks`, `test`, `build` | Commands for each stage |
| `stages` | Stages run for `develop` (release branches and `main` always run all) |
| `publish.<platform>.beta` | Publishing from `develop` |
| `publish.<platform>.production` | Publishing to production |
| `production_branch` | A branch that publishes to production with no approval |

## Keys

Store keys, signing files and passwords stay on the build Mac, outside git. Never commit them, print them or put them in `ci.json`.

## When a run fails

| Message | What to do |
|---|---|
| `NOT SET UP` | A key or settings file named in the log is missing on the build Mac |
| Build waits for a free executor | Jenkins runs one build at a time |
