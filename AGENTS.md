# Personal website: instructions for agents

## Branches, CI and publishing

Jenkins and fastlane build and publish this project. Read [ci/README.md](ci/README.md) before you push, merge or release.

- Merging or pushing to `main` deploys production with no approval.
- Work on a feature branch. Ask the owner before pushing or merging into a branch that publishes.
- Never press **Approve** in Jenkins, and never publish by hand, unless the owner asks.
- Never commit, print or move store keys, signing files or passwords.
- When a change alters how the project is built or published, update `ci/ci.json` and `ci/README.md` with it.
