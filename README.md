# Personal website

Source of [mohamedfaridelsherbini.com](https://www.mohamedfaridelsherbini.com), the portfolio of **Mohamed ElSherbini**. It is a Kotlin and Ktor app that renders HTML on the server, in English and German, from JSON content files. It runs on Cloud Run behind Firebase Hosting.

The repository is public. Keep secrets in GitHub Actions or Google Cloud, never in the code.

## What is inside

- Four Gradle modules: `domain`, `application`, `infrastructure`, `bootstrap`
- English pages at `/`, German pages at `/de/`
- Content in `infrastructure/src/main/resources/content/`, German text in its `de/` folder
- Snapshot tests for the rendered HTML, plus ktlint
- Automatic deploys from `main` with GitHub Actions

## Quick start

1. Clone the repository and `cd personal_website`.
2. Edit the content files if you want your own text.
3. Run the server:
   ```bash
   ./gradlew :bootstrap:run
   ```
4. Open `http://localhost:8080`.

## Admin panel

- `/admin` uses Google sign-in. Set `GOOGLE_CLIENT_ID`, `GOOGLE_CLIENT_SECRET`, `ADMIN_GOOGLE_EMAIL` and `SESSION_SECRET` first, or it stays disabled. See [`DEPLOYMENT.md`](DEPLOYMENT.md).
- You can add and edit projects, and edit the content files, in the browser. Set `CONTENT_DIR` to save somewhere else.
- A PDF upload replaces the English CV, `Mohamed_ElSherbini_CV_EN.pdf`. `RESUME_DIR` and `RESUME_FILENAME` change where it is saved.
- Changes show at once. On Cloud Run they are lost when the instance restarts, so commit changes you want to keep.

## Documentation

- [`docs/DEVELOPMENT.md`](docs/DEVELOPMENT.md): setup, running, tests, lint
- [`docs/ARCHITECTURE.md`](docs/ARCHITECTURE.md): modules and where to change things
- [`DEPLOYMENT.md`](DEPLOYMENT.md): Cloud Run and Firebase Hosting setup
- [`DESIGN.md`](DESIGN.md): colors, type and layout
- [`docs/ROADMAP.md`](docs/ROADMAP.md): ideas for later

## Deployment

1. **CI** (`.github/workflows/ci.yml`) runs ktlint, tests and a `shadowJar` build on every push and pull request to `main`.
2. **Deploy** (`.github/workflows/deploy-cloud-run.yml`) runs after CI passes on `main`. It runs `gcloud run deploy --source .`, then `firebase deploy --only hosting`.
3. **Manual deploy**, for emergencies or the first run:
   ```bash
   gcloud run deploy personal-website --source . --project personal-website-d0cd0 --region europe-west3 --allow-unauthenticated
   firebase deploy --only hosting --project personal-website-d0cd0
   ```

The old DigitalOcean files (`.deploy.sh`, `docker-compose.yml`, `.do/app.yaml`) are no longer used by CI. They stay as a fallback.

## GitHub Actions secrets

Set these in Settings → Environments → `Deploy info`:

- `GCP_SA_KEY`: JSON key of the `gh-deployer` service account
- `GCP_PROJECT_ID`: `personal-website-d0cd0`
- `GOOGLE_CLIENT_ID`, `GOOGLE_CLIENT_SECRET`, `ADMIN_GOOGLE_EMAIL`, `SESSION_SECRET`: Google sign-in for `/admin`

## Tech stack

Kotlin, Ktor, Koin, Gradle, ktlint, Docker, GitHub Actions. The admin pages use `kotlinx.html`.

## Contributing

Fork it and replace the content with yours. Pull requests are welcome.

## License

[MIT](LICENSE)
