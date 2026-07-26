# Library Management System

A full-stack **Library Management System** built with **Spring Framework MVC** (not Spring Boot),
**Spring Data JPA**, **Hibernate**, **JSP/JSTL**, and **Bootstrap 5** — architecturally derived from
the classic Spring PetClinic sample, with the veterinary domain replaced by a library domain:

| PetClinic     | Library Management System |
|---------------|----------------------------|
| Owner         | Member                     |
| Pet           | Book                       |
| PetType       | Category                   |
| Visit         | BookIssue                  |
| Vet           | Librarian                  |
| ClinicService | LibraryService              |

> **Honesty note:** this project was generated and hand-reviewed by an AI assistant working from your
> spec. It was **not** compiled or run against a live Maven/Tomcat/MySQL stack while being written
> (the sandbox used to build it has no network access to Maven Central). Everything has been written and
> re-checked carefully for correctness, but run a first local build yourself (see below) before treating
> this as production-ready, and see `KNOWN_LIMITATIONS.md` for corners that were intentionally simplified.

---

## 1. Technology Stack

- Java 17
- Spring Framework 5.3 (MVC, ORM, TX) — **not** Spring Boot
- Spring Data JPA + Hibernate 5.6
- Maven
- JSP + JSTL, Bootstrap 5, Font Awesome, Chart.js
- MySQL 8
- Tomcat 9 (Servlet 4.0 / `javax.*` namespace — this is why Spring 5.3 is used instead of Spring 6/7,
  which moved to `jakarta.*` and requires Tomcat 10+)

## 2. Project Structure

```
library-management-system/
├── pom.xml
├── db/
│   ├── create_tables.sql       # Full schema DDL (PK/FK/indexes/constraints)
│   └── insert.sql              # Sample seed data
├── docker/
│   ├── Dockerfile
│   ├── docker-compose.yml
│   └── nginx.conf
├── k8s/
│   ├── configmap.yaml
│   ├── secret.yaml
│   ├── mysql-deployment.yaml
│   ├── deployment.yaml
│   ├── service.yaml
│   └── ingress.yaml
├── Jenkinsfile
├── .github/workflows/ci.yml
└── src/
    ├── main/java/com/library/management/
    │   ├── model/          # Book, Member, Category, Librarian, BookIssue, enums
    │   ├── repository/     # Spring Data JPA repositories
    │   ├── service/        # LibraryService + impl, business rules
    │   ├── web/            # Controllers (Auth, Dashboard, Book, Member, Category, Librarian, Issue, Report)
    │   ├── validator/      # BookValidator, MemberValidator
    │   ├── formatter/      # CategoryFormatter
    │   ├── config/         # LmsWebAppInitializer (replaces web.xml)
    │   └── util/           # PasswordUtils
    ├── main/resources/
    │   ├── spring/         # business-config, datasource-config, mvc-core-config, mvc-view-config
    │   ├── messages/       # i18n bundle
    │   └── db/             # copies of the SQL scripts, bundled for reference
    └── main/webapp/
        ├── WEB-INF/jsp/     # login, dashboard, books, members, categories, librarians, issues, reports
        ├── WEB-INF/tags/    # layout.tag (navbar+sidebar), pagination.tag
        └── resources/       # css/js/images
```

## 3. Modules Implemented

- **Authentication** — admin/librarian login, logout, session management (30-minute timeout), and
  role-based access (only `ADMIN` accounts can manage Librarian records).
- **Dashboard** — total books, available copies, issued books, members, categories, overdue books,
  recent issues table, overdue table, and two Chart.js charts (books-by-category doughnut, snapshot bar).
- **Book module** — CRUD, keyword search (title/author/ISBN), category filter, pagination, column
  sorting, server-side + Bean Validation, book cover image upload (stored on disk, served via
  `/uploads/**`).
- **Member module** — CRUD, keyword search, validation (email format, 10-digit phone), membership
  status, registration date.
- **Category module** — CRUD, name + description, delete-guard when books are still assigned.
- **Librarian module** — CRUD, username/password (SHA-256 hashed), role (`ADMIN`/`LIBRARIAN`),
  restricted to admins.
- **Book Issue module** — issue, return, renew (max 2 renewals, blocked while overdue), automatic
  fine calculation (`$5/day` late), issue history per member, due-date tracking, live book-availability
  updates on issue/return.
- **Reports** — issued books, available books, overdue books (with live fine estimate + one-click
  return), books by category (with chart), per-member loan history.

## 4. Database Setup (MySQL 8)

```bash
mysql -u root -p < db/create_tables.sql
mysql -u root -p < db/insert.sql
```

This creates the `library_db` schema with all tables, primary keys, foreign keys
(`fk_books_category`, `fk_issues_book`, `fk_issues_member`), unique constraints (ISBN, email, username),
check constraints, and indexes, then loads sample categories, books, members, librarians, and loan
history.

Default logins (from `insert.sql`):

| Username     | Password       | Role       |
|--------------|----------------|------------|
| `admin`      | `admin123`     | ADMIN      |
| `jlibrarian` | `librarian123` | LIBRARIAN  |

> By default `hibernate.hbm2ddl.auto=update` is set in
> `src/main/resources/spring/data-access.properties`, so the app will also auto-create/adjust tables
> on startup if you skip `create_tables.sql`. For a real deployment, run the SQL scripts explicitly and
> switch that property to `validate`.

### Configuration via environment variables

`data-access.properties` reads:

- `DB_HOST` (default `localhost`)
- `DB_PORT` (default `3306`)
- `DB_NAME` (default `library_db`)
- `DB_USERNAME` (default `root`)
- `DB_PASSWORD` (default `root`)

## 5. Build & Run Locally

**Prerequisites:** JDK 17, Maven 3.8+, MySQL 8 running locally (or via Docker, see below).

```bash
# 1. Create the schema
mysql -u root -p < db/create_tables.sql
mysql -u root -p < db/insert.sql

# 2. Build
mvn clean package

# 3a. Quick local run with embedded Jetty (fastest way to try it out)
mvn jetty:run
# → http://localhost:8080

# 3b. OR deploy the WAR to Tomcat 9
cp target/library-management-system.war $CATALINA_HOME/webapps/
$CATALINA_HOME/bin/startup.sh
# → http://localhost:8080/library-management-system
```

### Import into Eclipse / STS

1. `File → Import → Existing Maven Project`, select the project root.
2. Ensure Project Facets: Java 17, Dynamic Web Module 4.0.
3. `Run As → Run on Server`, choose a Tomcat 9 server runtime.

## 6. Run Tests

```bash
mvn test
```

Included: model tests (`BookIssueTest` — fine/overdue math), a Mockito-based service test
(`LibraryServiceImplTest` — issue/return/renew business rules), an H2-backed repository test
(`BookRepositoryTest`), and a MockMvc controller test (`CategoryControllerTest`).

## 7. Docker

```bash
cd docker
docker compose up --build
```

This starts three containers: `mysql` (seeded automatically from `db/create_tables.sql` +
`db/insert.sql` via `docker-entrypoint-initdb.d`), `app` (Tomcat 9 + the WAR), and `nginx`
(reverse proxy on port 80 → app on 8080). See `docker/docker-compose.yml` and `docker/nginx.conf`.

## 8. Kubernetes

Manifests live in `k8s/`:

- `configmap.yaml` — non-secret app configuration (DB host/port/name).
- `secret.yaml` — DB credentials (base64-encoded placeholders — **replace before real use**).
- `mysql-deployment.yaml` — single-replica MySQL with a `PersistentVolumeClaim`.
- `deployment.yaml` — the app Deployment (readiness/liveness probes against `/login`).
- `service.yaml` — ClusterIP Service for the app.
- `ingress.yaml` — Ingress routing a hostname to the Service.

```bash
kubectl apply -f k8s/configmap.yaml
kubectl apply -f k8s/secret.yaml
kubectl apply -f k8s/mysql-deployment.yaml
kubectl apply -f k8s/deployment.yaml
kubectl apply -f k8s/service.yaml
kubectl apply -f k8s/ingress.yaml
```

## 9. CI/CD

- **Jenkinsfile** — checkout → `mvn -B clean verify` → build Docker image → push → (placeholder)
  `kubectl apply` deploy stage.
- **`.github/workflows/ci.yml`** — GitHub Actions pipeline: checkout, set up JDK 17, `mvn -B verify`,
  upload the WAR as a build artifact.

Both pipelines assume a Maven Central-reachable build agent; they were written to standard, widely
used plugin versions but — like the rest of this project — were not executed against a live Jenkins/
GitHub Actions runner as part of generating this repository.

## 10. Endpoint Reference

| Method | Path                              | Description                         |
|--------|------------------------------------|--------------------------------------|
| GET/POST | `/login`, `/logout`              | Authentication                       |
| GET    | `/dashboard`                      | Dashboard with metrics + charts      |
| GET    | `/books?keyword=&categoryId=&page=&sortBy=&sortDir=` | Paginated/sorted/filterable book list |
| GET/POST | `/books/new`, `/books/{id}/edit` | Create / update a book (multipart for image) |
| GET    | `/books/{id}`                     | Book details                         |
| POST   | `/books/{id}/delete`              | Delete a book                        |
| GET    | `/members`, `/members/{id}`       | Member list / details + loan history |
| GET/POST | `/members/new`, `/members/{id}/edit` | Create / update a member         |
| GET    | `/categories`                     | Category list                        |
| GET/POST | `/categories/new`, `/categories/{id}/edit` | Create / update a category |
| GET    | `/librarians` *(ADMIN only)*      | Librarian list                       |
| GET    | `/issues?keyword=&status=&page=`  | Issue list                           |
| GET/POST | `/issues/new`                   | Issue a book to a member             |
| POST   | `/issues/{id}/return`             | Return a book, compute fine          |
| POST   | `/issues/{id}/renew`              | Renew a loan (max 2x, not if overdue)|
| GET    | `/reports/issued-books` etc.      | Reports module                       |

## 11. Screenshots

Not included in this generated repository. Suggested placeholders once you run the app:

```
docs/screenshots/login.png
docs/screenshots/dashboard.png
docs/screenshots/books-list.png
docs/screenshots/book-form.png
docs/screenshots/issue-book.png
docs/screenshots/reports.png
```

## 12. Security Note

Passwords are hashed with SHA-256 (`PasswordUtils`) rather than a salted, adaptive algorithm like
BCrypt, to avoid pulling in the full Spring Security dependency tree for a project scoped as plain
Spring MVC with hand-rolled session auth. If you plan to run this beyond a demo, swap in Spring
Security + BCrypt.
