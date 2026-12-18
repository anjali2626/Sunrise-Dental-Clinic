# Sunrise Dental Clinic Management System

A web-based Dental Clinic Management System developed to support the digital management of dental clinic operations. The application uses a Java backend, a responsive web frontend, and a MySQL-compatible cloud database.

## 🌐 Live Demo

- **Frontend:** https://sunrise-dental-clinic-uqrj.onrender.com
- **Backend:** https://sunrise-dental-backend.onrender.com
- **GitHub Repository:** https://github.com/anjali2626/Sunrise-Dental-Clinic

## 📌 Project Overview

The Sunrise Dental Clinic Management System is a full-stack web application developed to demonstrate the implementation of a web-based management solution using Java, JavaScript, and MySQL.

The system follows a client-server architecture, where the frontend communicates with a Java backend through REST-style API requests. The backend handles application logic and database operations using JDBC.

The application is deployed using Render, with TiDB Cloud providing the hosted database.

## 🛠️ Technologies Used

### Frontend
- HTML5
- CSS3
- JavaScript

### Backend
- Java
- JDBC
- HTTP Server
- REST-style API endpoints

### Database
- MySQL
- TiDB Cloud

### Testing
- JUnit
- Manual Testing

### Development & Deployment Tools
- Eclipse IDE
- Visual Studio Code
- Git & GitHub
- Render
- Docker

## 🏗️ System Architecture

The application follows a three-tier architecture:

1. **Presentation Layer:** HTML, CSS, and JavaScript provide the user interface.
2. **Application Layer:** Java handles authentication, application logic, API requests, and database operations.
3. **Database Layer:** MySQL-compatible TiDB Cloud stores application data.

```text
             User
              |
              v
       Web Frontend
      (HTML, CSS, JS)
              |
              v
        Java Backend
       (HTTP Server)
              |
              v
        JDBC Connector
              |
              v
       TiDB Cloud Database
```

## 🚀 Deployment

The application is deployed using the following services:

| Component | Hosting Service |
|---|---|
| Frontend | Render Static Site |
| Backend | Render Web Service (Docker) |
| Database | TiDB Cloud |

### Backend Configuration

The backend uses environment variables to configure the database connection.

Required environment variables:

```env
DB_URL=jdbc:mysql://YOUR_TIDB_HOST:4000/sunrise_dental_clinic?sslMode=VERIFY_IDENTITY
DB_USERNAME=YOUR_TIDB_USERNAME
DB_PASSWORD=YOUR_TIDB_PASSWORD
```

Database credentials are configured through the Render environment settings and are not stored in the source code.

### Frontend Configuration

The frontend connects to the deployed backend through its API base URL.

Example:

```javascript
window.SUNRISE_API_BASE_URL =
    "https://sunrise-dental-backend.onrender.com/api";
```

## 💻 Local Development Setup

Follow these steps to run the project locally.

### Prerequisites

- Java Development Kit (JDK)
- MySQL Server or WAMP
- Eclipse IDE or another Java IDE
- Visual Studio Code or another code editor
- Git

### 1. Clone the Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

Navigate into the project directory:

```bash
cd Sunrise_Dental_Clinic
```

### 2. Configure the Database

Create a MySQL database:

```sql
CREATE DATABASE sunrise_dental_clinic;
```

Import or execute the project's database schema to create the required tables.

### 3. Configure the Database Connection

For local development, the application uses the following default configuration:

```text
Database: sunrise_dental_clinic
Host: localhost
Port: 3306
Username: root
Password: 
```

Alternatively, configure the following environment variables:

```env
DB_URL=jdbc:mysql://localhost:3306/sunrise_dental_clinic
DB_USERNAME=root
DB_PASSWORD=YOUR_LOCAL_DATABASE_PASSWORD
```

### 4. Run the Backend

Open the Java project in Eclipse or your preferred Java IDE.

Ensure the required dependencies are available, configure the database connection, and run the backend application.

### 5. Run the Frontend

Open the frontend directory in Visual Studio Code.

Run the frontend using a local development server, such as the VS Code Live Server extension.

Ensure the frontend API configuration points to your locally running backend.

## 🔐 Security Considerations

- Database credentials are managed through environment variables.
- Passwords are stored as password hashes rather than plain text.
- Database access is handled through JDBC.
- Sensitive configuration files and credentials should not be committed to GitHub.

**Note:** The current password-hashing implementation is intended for this project demonstration. A production healthcare application should use a dedicated password-hashing algorithm such as BCrypt or Argon2 and undergo appropriate security and privacy reviews.

## 🧪 Testing

The project includes backend testing using JUnit and manual testing to verify application functionality.

Testing covers relevant application logic, authentication behaviour, and API operations.

## 👩‍💻 Developer

**Anjali Aravinthan**

BSc (Hons) Software Engineering Undergraduate

GitHub: [Your GitHub Profile]

Portfolio: https://anjali2626.github.io/ProfilePage/

---

⭐ If you find this project interesting, feel free to explore the repository.