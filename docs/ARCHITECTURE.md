# Architecture

The app has four Gradle modules. Inner modules do not depend on outer ones.

| Module | Holds |
|---|---|
| `domain` | Entities, repository interfaces, use cases |
| `application` | Website queries and services, view models, ports for the view and the render cache |
| `infrastructure` | JSON repositories, HTML components and templates, routes, render cache, admin panel |
| `bootstrap` | Entry point, Koin wiring, static files |

## A page request

1. A route in `infrastructure/.../web/routing/` receives the request.
2. It asks the application layer for the page in one language.
3. The use cases read content through the repository interfaces.
4. The HTML components build the page as text.
5. The render cache keeps the result.

The admin pages are separate and use `kotlinx.html`.

## Where to change things

| To change | Edit |
|---|---|
| Page content | `infrastructure/src/main/resources/content/` |
| Button labels and headings | `infrastructure/.../web/view/i18n/SiteText.kt` |
| Layout and colors | `bootstrap/src/main/resources/static/css/style.css` |
| Page sections | `infrastructure/.../web/view/components/` |
| URLs | `infrastructure/.../web/routing/`, registered in `Routes.kt` |
| Images, scripts, CV files | `bootstrap/src/main/resources/static/` |
