# CI/CD

This website has its own pipeline: [`Jenkinsfile`](Jenkinsfile) and [`gate.py`](gate.py). It does not use the shared `~/ci` engine or GitHub Actions. Read this before you push or merge.

Jenkins runs on the build Mac (<http://127.0.0.1:8080>) and only works while that Mac is on.

## What each branch does

| Branch | What Jenkins does |
|---|---|
| `main`, `develop`, `release/*` | Lint, test, build, then **production at once, with no approval** |
| Other branches and pull requests | Nothing |

## Bumping the version

Raise `BUILD_NUMBER` in [`version.properties`](../version.properties) in the change you want published.

| What changed since the last publish | What runs |
|---|---|
| Only `*.md`, `docs/` or `design/` | Nothing |
| Code, same `BUILD_NUMBER` | Lint and tests |
| Code, higher `BUILD_NUMBER` | Everything, including the deploy |

All branches share one record, since they publish to the same production. A branch that does not contain the published commit is only linted and tested: merge the published branch into it first. A run is recorded only when all of it succeeds.

## Stages

Plan, Lint (one stage per module), Test core modules, Test web, Build JAR, Deploy Cloud Run, Deploy Hosting, Record. The failed stage names the part that broke.

## The Jenkins job

The job is `personal-website`, a **Multibranch Pipeline**. To create it again: **New Item**, then

- Branch source: Git, `https://github.com/mohamedfaridelsherbini/personal_website`
- Behaviour **Filter by name (with wildcards)**: include `main develop release/*`
- Build configuration: script path `ci/Jenkinsfile`
- Scan triggers: periodically, every 1 minute

What was published last is kept in `$JENKINS_HOME/personal-website-published/`, outside the job, so recreating or renaming the job keeps it.

The build Mac needs Java 21, `gcloud` and `firebase` (installed through nvm), both signed in.

## When a run fails

Fix it and push, or press **Build Now** on the branch to run the same commit again.
