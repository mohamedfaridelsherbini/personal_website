# Deployment Guide

Production runs on **Cloud Run** (container) behind **Firebase Hosting** (custom domain, CDN, TLS). Jenkins deploys `main`, `develop` and `release/*` when `BUILD_NUMBER` was raised and lint, tests and the build pass; see [`ci/README.md`](ci/README.md). The old DigitalOcean path is described at the end.

## Prerequisites

- Java 21
- Docker (for local container testing)
- A Google Cloud project with billing enabled and Firebase added to it (this repo targets `personal-website-d0cd0` via `.firebaserc`)
- `gcloud` and `firebase` CLIs installed locally for one-time setup and manual deploys

## Local Development

```bash
./gradlew :bootstrap:run
# Access at http://localhost:8080
```

## Docker (local only)

```bash
docker build -t personal-website .
docker run -p 8080:8080 personal-website
# or
docker-compose up -d
```

The `Dockerfile` is a multi-stage build (Gradle build stage → slim JRE runtime stage), so it builds from source — no pre-built jar is required, which lets Cloud Build run it directly via `gcloud run deploy --source .`.

## Cloud Run + Firebase Hosting

### One-time GCP setup

Run these yourself (they need your authenticated `gcloud`/`firebase` session):

```bash
gcloud auth login
gcloud config set project personal-website-d0cd0

gcloud services enable run.googleapis.com artifactregistry.googleapis.com cloudbuild.googleapis.com
```

Jenkins publishes with the `gcloud` and `firebase` sign-ins available on the build Mac, so that machine needs access to the project.

### Admin sign-in with Google

`/admin` is protected by Google sign-in and stays disabled (404) until all four values below are set.

1. In Google Cloud Console → **APIs & Services → Credentials**, create an **OAuth client ID** (type *Web application*). Add the authorized redirect URI `https://www.mohamedfaridelsherbini.com/admin/auth/callback` (and `http://localhost:8080/admin/auth/callback` for local use).
2. Set these on the Cloud Run service. Jenkins deploys without `--set-env-vars`, so the service keeps them between deploys:
   - `GOOGLE_CLIENT_ID` / `GOOGLE_CLIENT_SECRET` — from the OAuth client
   - `ADMIN_GOOGLE_EMAIL` — the one Google account allowed in (must be a verified Google email)
   - `SESSION_SECRET` — a random string of 16+ characters, e.g. `openssl rand -hex 32`

   ```bash
   gcloud run services update personal-website --project personal-website-d0cd0 --region europe-west3 \
     --update-env-vars "GOOGLE_CLIENT_ID=…,GOOGLE_CLIENT_SECRET=…,ADMIN_GOOGLE_EMAIL=…,SESSION_SECRET=…"
   ```
3. Local run: `SITE_BASE_URL=http://localhost:8080 GOOGLE_CLIENT_ID=… GOOGLE_CLIENT_SECRET=… ADMIN_GOOGLE_EMAIL=you@gmail.com SESSION_SECRET=… ./gradlew :bootstrap:run`.

The session cookie is named `__session` because Firebase Hosting only forwards that cookie to Cloud Run. Sessions last 8 hours.

### First manual deploy (verifies everything before wiring CI)

This publishes to production. Use `--update-env-vars`, which keeps the variables already on the service; `--set-env-vars` replaces them all and would remove the admin sign-in settings.

```bash
gcloud run deploy personal-website \
  --source . \
  --project personal-website-d0cd0 \
  --region europe-west3 \
  --allow-unauthenticated \
  --update-env-vars "SITE_BASE_URL=https://www.mohamedfaridelsherbini.com"

firebase deploy --only hosting --project personal-website-d0cd0
```

### Custom domain

In the Firebase console: **Hosting → Add custom domain** → `www.mohamedfaridelsherbini.com` (and the apex if desired). Firebase gives you TXT/A/CNAME records to add at your DNS registrar; propagation + TLS issuance can take up to 24h. Keep the domain pointed at Firebase Hosting, not directly at Cloud Run — Hosting is what terminates TLS and applies the `firebase.json` rewrite to the Cloud Run service.

### Continuous deployment

The website's own Jenkins pipeline checks GitHub every minute. On `main`, `develop` and `release/*`, when `BUILD_NUMBER` was raised, it runs ktlint, the tests and `shadowJar`, then `gcloud run deploy --source .` (Cloud Build builds the Dockerfile) and `firebase deploy --only hosting`, with no approval step. The rules are in [`ci/README.md`](ci/README.md), the commands in [`ci/Jenkinsfile`](ci/Jenkinsfile).

### Storage note

Cloud Run's filesystem is ephemeral per revision/instance. The `/admin` panel's "save" writes JSON content and résumé uploads to local disk (`CONTENT_DIR`/`RESUME_DIR`) — on Cloud Run those edits do **not** persist across redeploys or scale-to-zero. If in-browser content editing needs to survive, migrate `AdminContentService` to Cloud Storage/Firestore first. For now, content changes should go through git (edit the JSON in `infrastructure/src/main/resources/content/`, commit, push).

## Legacy: DigitalOcean droplet

The droplet path (`.deploy.sh`, `docker-compose.yml`, `.do/app.yaml`) is no longer wired into CI but is left in the repo in case you need a fallback. See git history for the old GitHub Actions `ci.yml` deploy job and required `DEPLOY_HOST`/`DEPLOY_USER`/`DEPLOY_SSH_KEY`/`DEPLOY_PATH` secrets.
