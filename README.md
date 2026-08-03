# 📰 VerifyIQ – AI-Powered News Verification Platform

VerifyIQ is a full-stack web application that helps users verify the credibility of news articles using AI-powered analysis. The platform fetches real-time news, analyzes articles using Google Gemini AI, applies rule-based verification, and presents users with a credibility score along with detailed reasoning.

---

## 🚀 Features

- 🔐 User Registration & Login using JWT Authentication
- 📰 Fetch latest news using GNews API
- 🤖 AI-powered news credibility analysis using Google Gemini
- 📊 Rule-based credibility scoring engine
- ⭐ Bookmark verified articles
- 👨‍💼 Admin dashboard for news management
- 🛡️ Secure REST APIs with Spring Security
- 💾 Persistent storage using MySQL
- ⚡ Exception handling with GlobalExceptionHandler

---

# 🏗️ System Architecture

```text
                  +------------------+
                  |     React UI     |
                  +--------+---------+
                           |
                     REST API Calls
                           |
                           ▼
                +----------------------+
                |   Spring Boot API    |
                +----------------------+
                 |        |        |
                 |        |        |
                 ▼        ▼        ▼
          JWT Authentication
          News Service
          AI Verification
                 |
                 ▼
      Google Gemini API
                 |
                 ▼
      Rule Engine + Score Aggregator
                 |
                 ▼
             MySQL Database
```

---

# 🛠️ Tech Stack

### Backend

- Java 17
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- Maven

### Database

- MySQL

### Frontend

- React
- Axios

### AI & External APIs

- Google Gemini API
- GNews API

---

# 📂 Project Structure

```
VerifyIQ
│
├── src
│   ├── main
│   │   ├── java/com/example
│   │   │   ├── controller
│   │   │   ├── service
│   │   │   ├── repository
│   │   │   ├── security
│   │   │   ├── config
│   │   │   ├── dto
│   │   │   ├── Entity
│   │   │   └── exception
│   │   │
│   │   └── resources
│   │
│   └── test
│
└── pom.xml
```

---

# 🔐 Authentication Flow

```text
User Login
      │
      ▼
Spring Security
      │
      ▼
JWT Generated
      │
      ▼
Client Stores Token
      │
      ▼
Authorization:
Bearer <JWT Token>
      │
      ▼
Protected APIs
```

---

# 🤖 AI Verification Workflow

```text
User Selects News
        │
        ▼
Spring Boot Backend
        │
        ▼
Fetch News Details
        │
        ▼
Google Gemini API
        │
        ▼
AI Response
        │
        ▼
Rule Engine
        │
        ▼
Score Aggregator
        │
        ▼
Credibility Result Returned
```

---

# 📡 REST API Endpoints

## Authentication

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | `/register` | Register User |
| POST | `/login` | Login User |

---

## News

| Method | Endpoint | Description |
|---------|----------|-------------|
| GET | `/news` | Fetch Latest News |
| POST | `/verify` | Verify News Article |

---

## Bookmark

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | `/bookmark` | Save Bookmark |
| GET | `/bookmark` | View Bookmarks |

---

## Admin

| Method | Endpoint | Description |
|---------|----------|-------------|
| GET | `/admin/news` | Manage News |

---

# 🗄️ Database

### User

- id
- username
- email
- password
- role

### News

- id
- title
- content
- source
- credibilityScore
- verificationStatus

### Bookmark

- id
- userId
- newsId

---

# 📌 Key Components

## Controllers

- AuthController
- NewsController
- BookmarkController
- AdminController

---

## Services

- AuthService
- NewsService
- AiVerificationService
- RuleEngineService
- ScoreAggregatorService
- SourceVerificationService
- BookmarkService
- AdminService

---

## Security

- Spring Security
- JWT Authentication Filter
- CustomUserDetailsService

---

## Repository Layer

- UserRepository
- NewsRepository
- BookmarkRepository

---

# ✨ Highlights

- AI-assisted fake news detection
- JWT-based authentication
- Secure REST APIs
- Layered architecture
- DTO-based communication
- Exception handling
- Rule-based scoring
- External API integration
- Clean separation of concerns

---

# ⚙️ Setup Instructions

## Clone Repository

```bash
git clone https://github.com/Srushtee1706/VerifyIQ.git
```

## Navigate

```bash
cd VerifyIQ
```

## Configure

Update `application.properties`:

```properties
spring.datasource.url=
spring.datasource.username=
spring.datasource.password=

gnews.api.key=
gemini.api.key=
```

> Never commit real API keys or passwords.

## Run Backend

```bash
mvn spring-boot:run
```

---

# 🚀 Future Enhancements

- Docker Support
- Redis Caching
- Refresh Token Authentication
- Role-Based Access Control (RBAC)
- Swagger/OpenAPI Documentation
- Email Verification
- CI/CD using GitHub Actions
- Kubernetes Deployment

---

# 👩‍💻 Author

**Srushtee Abhijit Patil**

- GitHub: https://github.com/Srushtee1706
- LinkedIn: *(Add your LinkedIn profile URL here)*

---

## ⭐ If you found this project useful, consider giving it a star!
