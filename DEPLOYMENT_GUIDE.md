# Sunrise Dental Clinic – Cloud Deployment Guide

This update keeps the existing plain Java + `HttpServer` + JDBC architecture. It does not convert the project to Spring Boot and does not change the Eclipse development workflow.

## Files changed or added

### Updated Java files
- `src/com/sunrisedental/server/DentalClinicServer.java`
  - Reads the hosting provider's `PORT` environment variable.
  - Binds to `0.0.0.0`, as required by Render web services.
  - Adds `GET /health` for a health check.
  - Keeps the existing API controller routes.
- `src/com/sunrisedental/util/DatabaseConnection.java`
  - Reads `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` from environment variables.
  - Retains the WAMP local defaults, so local development can continue without setting environment variables.

### Updated frontend files
- Added `web/js/config.js` as the single place to configure the backend API URL.
- Updated `auth.js`, `dashboard.js`, `billing.js`, `patients.js`, `reports.js`, and `appointments.js` to use that shared setting.
- Added `config.js` before the page-specific scripts in all HTML pages that call the API.

### Deployment files
- `Dockerfile` compiles the existing Java source and starts `DentalClinicServer`.
- `.dockerignore` keeps Git history, local settings, and secrets out of the Docker build.
- `.gitignore` replaces the merge-conflict markers that were present in the uploaded `.gitignore`.
- `DEPLOYMENT_GUIDE.md` contains the deployment steps.

## Architecture after deployment

- Frontend: Render Static Site, publishing the `web` folder.
- Backend: Render Web Service using the root `Dockerfile`.
- Database: a hosted MySQL-compatible database. TiDB Cloud Starter is one option; it supports MySQL-compatible connections and requires TLS for public connections.

The local WAMP database is not accessible to a cloud-hosted Java service. You must create/import the database on a cloud database provider.

## Part A – Create the cloud database

1. Create a MySQL-compatible database instance (for example, TiDB Cloud Starter).
2. Create a database named `sunrise_dental_clinic`, or use the database name provided by your service.
3. Open the database's SQL editor or connect with a database client.
4. Import/run `database/schema.sql`.
5. If you want sample records, inspect `database/sample-data.sql` and import it only after checking that it contains demonstration data.
6. In the provider's connection panel, copy the host, port, username and password. For TiDB Cloud Starter, the public endpoint uses port `4000` and TLS; use the exact connection details and username prefix supplied by its Connect panel.

Do not use real patient records. Use fictional demonstration data only.

## Part B – Deploy the Java backend to Render

1. Push the updated project to GitHub. Keep `Dockerfile` at the repository root.
2. In Render, choose **New → Web Service** and connect the GitHub repository.
3. Set **Language/Runtime** to **Docker**.
4. Set **Dockerfile Path** to `./Dockerfile`.
5. Choose a region and a plan. A free instance is suitable for a portfolio demo, not a production clinic.
6. Add these environment variables in the Render service settings:

   - `DB_URL` = `jdbc:mysql://YOUR_DATABASE_HOST:4000/sunrise_dental_clinic?sslMode=VERIFY_IDENTITY`
   - `DB_USERNAME` = the exact database username from the provider
   - `DB_PASSWORD` = the database password

   Replace the host, database name, username and password with the values from your database provider. If the provider supplies a complete JDBC URL or additional TLS parameters, follow that provider's generated connection instructions. Never commit credentials to GitHub.

7. Do not set a fixed `PORT` unless the hosting provider specifically tells you to. Render supplies it automatically.
8. Deploy the service.
9. When deployment completes, open:
   `https://YOUR-BACKEND.onrender.com/health`

   Expected response:
   `{"status":"ok"}`

10. Also open the backend root URL. It should display:
    `Sunrise Dental Clinic Backend is running!`

If the health endpoint works but database-backed API requests fail, check the database URL, username/password, public endpoint access rules, TLS settings, and whether the schema was imported.

## Part C – Point the frontend to the deployed backend

1. Open `web/js/config.js`.
2. Replace the local URL:

   `http://localhost:8080/api`

   with your actual backend API base URL, for example:

   `https://YOUR-BACKEND.onrender.com/api`

3. Save and push this change to GitHub.
4. In Render, choose **New → Static Site** and connect the same repository.
5. Set the **Root Directory** to blank/root if the dashboard asks for it.
6. Set **Publish Directory** to `web`.
7. Deploy the static site.
8. Open the frontend URL and test login, patient search, appointments, billing and reports.

The frontend and backend are hosted on different origins, so the existing CORS response headers are used. If you later restrict CORS, allow only the deployed frontend domain.

## Part D – Eclipse local development remains the same

For local development:
- Start WAMP and make sure MySQL is running.
- Import `database/schema.sql` into phpMyAdmin if needed.
- Keep the default local API URL in `web/js/config.js`.
- Run `com.sunrisedental.server.DentalClinicServer` from Eclipse.
- Open `web/index.html` using a local static server (recommended) or your usual local frontend setup.

The Java backend defaults to port `8080` and the WAMP database defaults (`localhost:3306`, user `root`, blank password) when the environment variables are not set.

## Part E – Deployment verification checklist

- [ ] `/health` returns `{"status":"ok"}`.
- [ ] Frontend login page loads.
- [ ] Login request reaches the deployed backend.
- [ ] Patient list loads from the cloud database.
- [ ] Patient create/update/search functions work.
- [ ] Dentist and treatment lists load.
- [ ] Appointment create/update/search functions work.
- [ ] Billing functions work.
- [ ] Daily appointment and treatment/revenue reports work.
- [ ] Data remains available after refreshing the page.
- [ ] Browser developer console has no CORS or mixed-content errors.

## Important limitations and security notes

- This deployment is for a portfolio demonstration, not a real clinic or real patient data.
- The current project is a plain Java HTTP server, not a hardened production healthcare platform. Before any real use, add stronger authentication/session handling, authorization checks on every protected endpoint, HTTPS-only deployment, restricted CORS, input validation, audit logging, backups, and privacy/security controls.
- The current `HttpUtil` CORS policy allows `*`. That is convenient for a public demo, but should be restricted to the frontend's exact domain before production use.
- Do not commit database passwords, `.env` files, or real patient information.
- Render free web services may sleep when idle. The first request after inactivity can take longer. Do not describe a free demo deployment as an always-on production system.
