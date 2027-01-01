# Personal website: instructions for agents

## Branches, CI and publishing

This website's own Jenkins pipeline (`ci/Jenkinsfile`) builds and publishes it. Read [ci/README.md](ci/README.md) before you push, merge or release.

- Merging or pushing to `main`, `develop` or `release/*` with a raised `BUILD_NUMBER` deploys production with no approval.
- Work on a feature branch. Ask the owner before pushing or merging into a branch that publishes.
- Never publish by hand, unless the owner asks.
- Never commit, print or move store keys, signing files or passwords.
- When a change alters how the project is built or published, update `ci/Jenkinsfile` and `ci/README.md` with it.
