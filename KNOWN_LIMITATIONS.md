# Known Limitations & Simplifications

This file exists so nobody is surprised later. Being upfront about scope trade-offs:

1. **No live build verification.** This project was generated in a sandbox without access to Maven
   Central, so `mvn clean package` was never actually executed against it. All dependency
   coordinates/versions were chosen deliberately for mutual compatibility (Spring 5.3.x +
   Hibernate 5.6.x + `javax.*` Servlet/JPA APIs for Tomcat 9), and the code was hand-reviewed for
   import correctness, but you should run the first build yourself and treat any errors that surface
   as expected first-run friction, not sabotage.

2. **Authentication is hand-rolled, not Spring Security.** Login is a simple session-attribute check
   via a `HandlerInterceptor`, and passwords are SHA-256 hashes (unsalted). This was a deliberate
   trade-off to keep the stack "plain Spring MVC" as requested, rather than pulling in Spring Security.
   For real-world use, swap in Spring Security with BCrypt.

3. **Image upload storage is local disk**, under `${catalina.base}/library-uploads` (or the OS temp
   directory when running via `mvn jetty:run`), not cloud storage — fine for a single-instance demo,
   not for a horizontally-scaled deployment.

4. **CI/CD files (Jenkinsfile, GitHub Actions, Kubernetes manifests) are standard, plausible
   templates**, not validated against a live Jenkins controller, GitHub Actions runner, or Kubernetes
   cluster. Registry names, image tags, and ingress hostnames are placeholders you'll need to edit.

5. **Test coverage is representative, not exhaustive.** There's a model test, a Mockito service test
   covering the issue/return/renew business rules, one H2-backed repository test, and one MockMvc
   controller test — enough to prove each layer is wired correctly, not a full test suite for every
   method on every class.

6. **`hibernate.hbm2ddl.auto=update` is the default** in `data-access.properties` so a fresh database
   "just works" without running the SQL scripts first. Switch it to `validate` (and rely solely on
   `db/create_tables.sql`) before treating this as production configuration.

7. **Fine calculation** is a flat `$5/day` overdue, applied uniformly with no grace period or cap —
   simple by design; adjust `BookIssue.FINE_PER_DAY` / `LOAN_PERIOD_DAYS` to match real policy.
