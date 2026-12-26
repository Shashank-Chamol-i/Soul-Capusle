# Soul Capsule

Soul Capsule is a time-capsule application for writing messages and choosing when to reveal them. The repository contains a Spring Boot backend and a standalone HTML, CSS, and JavaScript frontend. The backend also provides scheduled email delivery and a Gemini-powered emotion analysis endpoint.

## What is included

- **Time capsules** — the backend stores public messages with a publication time and provides list and history endpoints.
- **Scheduled email** — save an email with a delivery time. An in-process scheduler sends it through the configured mail service and reloads future, unsent emails on startup.
- **Emotion analysis** — submit text to the Gemini integration for a short interpretation of its emotional tone.
- **Web interface** — landing, registration, login, and home pages provide a starting point for the user experience.

The frontend is served separately and its JavaScript points to `http://localhost:8080`. The home page currently displays newly entered capsule messages in the browser; the public-capsule API is available separately. The public-message controller currently uses a fixed user ID for history and deletion.

## Stack

Java 17, Spring Boot 3.5, Spring Web, Spring Data JPA, MySQL, Spring Mail, Maven, and vanilla HTML/CSS/JavaScript. The AI endpoint calls the Gemini API.

## Repository layout

```text
soul-backend/       Spring Boot application, Maven wrapper, and tests
  src/main/java/    Controllers, services, models, and repositories
  src/main/resources/application.properties
soul-frontend/     HTML pages, styles, scripts, and images
```

## Run locally

Prerequisites are Java 17, a MySQL database, and Maven or the included Maven wrapper. Email and AI features also require a configured SMTP service and Gemini API access.

1. Clone the repository and enter the backend directory.

   ```bash
   git clone https://github.com/Shashank-Chamol-i/Soul-Capusle.git
   cd Soul-Capusle/soul-backend
   ```

2. Create a local MySQL database and supply your own values for the application settings. The following Spring environment variables can override the corresponding properties in `application.properties`.

   | Setting | Purpose |
   | --- | --- |
   | `SPRING_DATASOURCE_URL` | JDBC URL, for example `jdbc:mysql://localhost:3306/soul_capsule` |
   | `SPRING_DATASOURCE_USERNAME` / `SPRING_DATASOURCE_PASSWORD` | Database connection |
   | `SPRING_MAIL_HOST` / `SPRING_MAIL_PORT` | SMTP server |
   | `SPRING_MAIL_USERNAME` / `SPRING_MAIL_PASSWORD` | Mail account |
   | `GEMINI_API_KEY` / `GEMINI_MODEL` | Gemini API access and model name |

   Keep local credentials outside committed files. The backend uses port 8080 by default.

3. Start the backend.

   ```bash
   ./mvnw spring-boot:run
   ```

   On Windows, use `.\mvnw.cmd spring-boot:run`. You can also run `mvn spring-boot:run` if Maven is installed.

4. From the repository root, serve the frontend in a second terminal.

   ```bash
   python -m http.server 5500 --directory soul-frontend
   ```

   Open [http://localhost:5500](http://localhost:5500). If you change the backend port, update the frontend URLs accordingly.

## API examples

| Method | Path | Purpose |
| --- | --- | --- |
| POST | `/api/public-capsule` | Create a public message with `messageContent` and an ISO local `publishTime` |
| GET | `/api/public-capsule/all` | List public messages |
| GET | `/api/public-capsule/history` | List messages for the current fixed user ID |
| DELETE | `/api/public-capsule/{id}` | Delete a message for that user ID |
| POST | `/api/email/schedule` | Schedule an email with `fromEmail`, `toEmail`, `subject`, `body`, and `scheduleTime` |
| POST | `/api/ai/chat` | Analyze text supplied as `{"prompt":"..."}` |

Run backend tests with `./mvnw test` from `soul-backend`. The application context test may require the same local configuration as the application.
