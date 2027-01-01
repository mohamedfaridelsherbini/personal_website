# CI/CD

This website has its own pipeline: [`Jenkinsfile`](Jenkinsfile) and [`gate.py`](gate.py). It does not use the shared `~/ci` engine or GitHub Actions. Read this before you push or merge.

Jenkins runs on the build Mac (<http://127.0.0.1:8080>) and only works while that Mac is on.

## What each branch does

| Branch | What Jenkins does |
|---|---|
| `main` | Lint, test, build, then **production at once, with no approval** |
| `develop` | Lint, test, build. Never publishes |
| Other branches and pull requests | Nothing |

## Bumping the version

Raise `BUILD_NUMBER` in [`version.properties`](../version.properties) in the change you want published.

| What changed since the branch's last successful run | What runs |
|---|---|
| Only `*.md`, `docs/` or `design/` | Nothing |
| Code, same `BUILD_NUMBER` | Lint and tests |
| Code, higher `BUILD_NUMBER` | Everything the branch allows |

`main` and `develop` are compared separately. A branch with no record yet counts as new, so the first run of `main` publishes. A run is recorded only when all of it succeeds.

## Stages

Plan, Lint (one stage per module), Test core modules, Test web, Build JAR, Deploy Cloud Run, Deploy Hosting, Record. The failed stage names the part that broke.

## Setting up the job (once)

Do these in order. Doing step 3 before step 1 would publish from the old shared job.

1. In `~/ci/projects.json`, remove the `personal-website` entry, then disable the old `personal-website` job.
2. In Jenkins: **New Item**, name it `website`, type **Multibranch Pipeline**.
   - Branch source: Git, `https://github.com/mohamedfaridelsherbini/personal_website`
   - Behaviour **Filter by name (with wildcards)**: include `main develop`
   - Build configuration: script path `ci/Jenkinsfile`
   - Scan triggers: periodically, every 1 minute
3. Merge this change into `main`. Until then the new job finds nothing to build.

The build Mac needs Java 21, `gcloud` and `firebase` (installed through nvm), both signed in.

## When a run fails

Fix it and push, or press **Build Now** on the branch to run the same commit again.
