# Development

## You need

- Java 21
- Nothing else: the Gradle wrapper is in the repository

## Content

All page content is JSON in `infrastructure/src/main/resources/content/`:

- `personal-info.json`: name, title, summary, contact links
- `work-experience.json`: jobs
- `education.json`: degrees
- `skills.json`: skill groups
- `personal-projects.json`: projects and case studies
- `languages.json`: spoken languages
- `de/`: German text for the files above

Fixed interface text, such as button labels, is in `SiteText.kt`. Restart the app after editing.

## Run

```bash
./gradlew :bootstrap:run
```

Then open `http://localhost:8080`.

To build and run one JAR:

```bash
./gradlew :bootstrap:shadowJar
java -jar bootstrap/build/libs/app-all.jar
```

## Test

```bash
./gradlew test
```

Expected HTML for the home page and one project page is in `infrastructure/src/test/resources/snapshots/`. After you change the text or markup on purpose, update it on your machine and check the diff:

```bash
UPDATE_SNAPSHOTS=true ./gradlew test
```

Do not set `UPDATE_SNAPSHOTS` in CI. The tests would overwrite the expected files and stop catching changes.

## Lint

```bash
./gradlew ktlintCheck
```

CI runs the same check. For the standalone ktlint tool:

```bash
./tools/install-ktlint.sh 1.2.1 .ktlint-bin/ktlint
```

```bash
.ktlint-bin/ktlint --version
```
