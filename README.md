# Personal website

Source of [mohamedfaridelsherbini.com](https://www.mohamedfaridelsherbini.com), the portfolio of **Mohamed ElSherbini**. It is a Kotlin and Ktor app that renders HTML on the server, in English and German, from JSON content files. It runs on Cloud Run behind Firebase Hosting.

The repository is public. Keep secrets in Google Cloud, never in the code.

## What is inside

- Four Gradle modules: `domain`, `application`, `infrastructure`, `bootstrap`
- English pages at `/`, German pages at `/de/`
- Content in `infrastructure/src/main/resources/content/`, German text in its `de/` folder
- Snapshot tests for the rendered HTML, plus ktlint
- Automatic deploys from `main` with Jenkins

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

Jenkins runs ktlint, tests and a `shadowJar` build on `main`, then deploys to Cloud Run and Firebase Hosting. The rules are in [ci/](ci/README.md).


## Tech stack

Kotlin, Ktor, Koin, Gradle, ktlint, Docker, Jenkins. The admin pages use `kotlinx.html`.

## Contributing

Fork it and replace the content with yours. Pull requests are welcome.

## License

[MIT](LICENSE)
