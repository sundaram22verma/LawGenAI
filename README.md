# ⚖️ LawGenAI - AI-Powered Court Case Analysis System (Backend)

**LawGenAI** is a comprehensive backend system designed to assist legal professionals by providing AI-driven insights into court cases. It offers tools for case management, outcome prediction, document handling, and various analytical features to streamline legal workflows.

---

## 📋 Table of Contents
- [Project Title & Description](#-LawGenAI---ai-powered-court-case-analysis-system-backend)
- [Features](#-features)
- [Tech Stack](#-tech-stack)
- [Project Structure](#-project-structure)
- [Setup & Installation](#-setup--installation)
- [API Endpoints](#-api-endpoints)
- [Usage Instructions](#-usage-instructions)
- [Screenshots or Demo](#-screenshots-or-demo)
- [Future Improvements](#-future-improvements)

---

## 🚀 Features

LawGenAI provides a robust set of features for legal case analysis and management:

### ✅ Fully Implemented Features
- **User Authentication & Authorization**: JWT-based secure login with role-based access (USER, LAWYER, JUDGE, ADMIN).
- **Legal Case CRUD Operations**: Create, read, update, delete, search, and filter legal cases.
- **Document Upload & Management**: Upload, download, and manage case-related documents stored in the `uploads/` directory.
- **Case Timeline Tracking**: Add and manage timeline events for cases.
- **AI-Powered Case Outcome Prediction**: Uses Groq API (Llama 3 model) to predict case outcomes based on case facts, with confidence scores.

### 🔄 Partially Implemented Features (Placeholder Logic)
- **Legal Argument Generation**: Basic rule-based argument generation (requires AI integration).
- **Legal Strategy Recommendation**: Rule-based strategy suggestions based on case issues.
- **Text Summarization**: Simple sentence-based summarization (not AI-powered).
- **Verdict Analysis**: Basic statistical analysis of verdicts and judge patterns.
- **Judge Profiling**: Statistical profiling of judges based on historical cases.
- **Legal Precedents Search**: Placeholder for finding relevant precedents.

---

## 🛠️ Tech Stack

- **Language**: Java 21
- **Framework**: Spring Boot 3.4.4
- **Database**: MySQL 8.x (with JPA/Hibernate)
- **Security**: Spring Security with JWT (JJWT library)
- **ORM**: Spring Data JPA
- **Mapping**: ModelMapper for DTO-Entity conversions
- **Validation**: Hibernate Validator
- **Web Client**: Spring WebFlux WebClient for external API calls
- **AI Integration**: Groq API (Llama 3-8B model)
- **Documentation**: SpringDoc OpenAPI (Swagger UI at `/swagger-ui.html`)
- **Build Tool**: Maven
- **Containerization**: Docker
- **Utilities**: Lombok for boilerplate reduction

---

## 📁 Project Structure

```
LawGenAI/
├── src/
│   ├── main/
│   │   ├── java/com/company/LawGenAI/
│   │   │   ├── LawGenAIApplication.java          # Main Spring Boot application class
│   │   │   ├── advices/                          # Global exception handlers and response wrappers
│   │   │   │   ├── ApiError.java
│   │   │   │   ├── ApiResponse.java
│   │   │   │   ├── GlobalExceptionHandler.java
│   │   │   │   └── GlobalResponseHandler.java
│   │   │   ├── config/                           # Configuration classes
│   │   │   │   ├── AppConfig.java                # ModelMapper and WebClient beans
│   │   │   │   ├── SecurityConfig.java           # Spring Security configuration
│   │   │   │   └── WebSecurityConfig.java        # Additional security settings
│   │   │   ├── controller/                       # REST API controllers
│   │   │   │   ├── AuthController.java           # Authentication endpoints
│   │   │   │   ├── CaseOutcomePredictionController.java
│   │   │   │   ├── CaseTimelineEventController.java
│   │   │   │   ├── DocumentController.java
│   │   │   │   ├── JudgeProfilingController.java
│   │   │   │   ├── LegalArgumentController.java
│   │   │   │   ├── LegalCaseController.java
│   │   │   │   ├── LegalPrecedentController.java
│   │   │   │   ├── LegalStrategyController.java
│   │   │   │   ├── SummarizerController.java
│   │   │   │   └── VerdictAnalyzerController.java
│   │   │   ├── dtos/                             # Data Transfer Objects
│   │   │   │   ├── ... (various DTOs for requests/responses)
│   │   │   ├── entities/                         # JPA entity classes
│   │   │   │   ├── ... (LegalCase, User, etc.)
│   │   │   ├── enums/                            # Enums
│   │   │   │   └── Roles.java                    # User roles
│   │   │   ├── exceptions/                       # Custom exceptions
│   │   │   ├── repository/                       # JPA repositories
│   │   │   ├── security/                         # Security-related classes
│   │   │   └── service/                          # Business logic services
│   │   └── resources/
│   │       └── application.yml                   # Application configuration
│   └── test/
│       └── java/com/company/LawGenAI/
│           └── LawGenAIApplicationTests.java      # Basic test class
├── uploads/                                      # Directory for uploaded documents
├── target/                                       # Maven build output
├── Dockerfile                                    # Docker containerization
├── pom.xml                                       # Maven dependencies and build config
├── mvnw & mvnw.cmd                               # Maven wrapper scripts
├── API_Documentation.md                          # Detailed API documentation
├── API_Documentation.json                        # API spec in JSON format
└── README.md                                     # This file
```

---

## ⚙️ Setup & Installation

### Prerequisites
- **Java 21** or higher
- **Maven 3.6+** (or use included Maven wrapper)
- **MySQL 8.x** server running locally or in Docker
- **Git** for cloning the repository

### Database Setup
1. Install and start MySQL server.
2. Create a database named `lawgenai` (or update `application.yml` accordingly).
3. Update database credentials in `src/main/resources/application.yml` if needed:
   ```yaml
   spring:
     datasource:
       username: your_username
       password: your_password
   ```

### Installation Steps
1. **Clone the repository**:
   ```bash
   git clone <repository-url>
   cd LawGenAI
   ```

2. **Build the project**:
   ```bash
   ./mvnw clean install
   ```

3. **Run the application**:
   ```bash
   ./mvnw spring-boot:run
   ```
   The application will start on `http://localhost:9090`.

4. **Access Swagger UI**:
   Open `http://localhost:9090/swagger-ui.html` for interactive API documentation.

### Docker Setup (Alternative)
1. **Build the Docker image**:
   ```bash
   docker build -t LawGenAI .
   ```

2. **Run with Docker** (ensure MySQL is running separately):
   ```bash
   docker run -p 9090:9090 LawGenAI
   ```

### Configuration
- **JWT Secret**: Update `jwt.secret-key` in `application.yml` for production.
- **Groq API**: Ensure `groq.api.key` is set for AI features.
- **Uploads Directory**: Configured as `uploads/`; ensure write permissions.

---

## 🔗 API Endpoints

The API is documented in `API_Documentation.md` and `API_Documentation.json`. Key endpoints include:

### Authentication
- `POST /auth/signup` - User registration
- `POST /auth/login` - User login (returns access token)
- `POST /auth/refresh` - Refresh access token

### Case Management
- `POST /api/cases` - Create case
- `GET /api/cases` - List all cases
- `GET /api/cases/{id}` - Get case by ID
- `PUT /api/cases/{id}` - Update case
- `DELETE /api/cases/{id}` - Delete case
- `GET /api/cases/search?keyword={keyword}` - Search cases
- `GET /api/cases/filter?...` - Filter cases

### Case Outcome Prediction
- `POST /api/predictions` - Predict case outcome (AI-powered)
- `GET /api/predictions/{caseId}` - Get prediction for a case

### Document Management
- `POST /api/documents/upload` - Upload document
- `GET /api/documents` - List all documents
- `GET /api/documents/{id}/download` - Download document
- `DELETE /api/documents/{id}` - Delete document

### Case Timeline Events
- `POST /api/timeline-events` - Add timeline event
- `GET /api/timeline-events/case/{caseId}` - Get events for a case
- `PUT /api/timeline-events/{eventId}` - Update timeline event
- `DELETE /api/timeline-events/{eventId}` - Delete timeline event

### Judge Profiling
- `GET /api/judge-profiling/{judgeName}` - Analyze judge's profile and patterns

### AI & Legal Analysis
- `POST /api/legal-arguments` - Generate AI-powered legal arguments
- `POST /api/legal-precedents` - Find relevant legal precedents
- `POST /api/strategies/recommend` - Recommend legal strategies
- `POST /api/summarizer` - Summarize legal text
- `POST /api/verdict-analysis` - Analyze court verdicts

**Base URL**: `http://localhost:9090`  
**Authentication**: Include `Authorization: Bearer <token>` header for protected endpoints.

---

## 📖 Usage Instructions

1. **Start the Application**: Follow setup steps above.

2. **Register/Login**: Use `/auth/signup` and `/auth/login` to get a JWT token.

3. **Manage Cases**: Create cases via `POST /api/cases`, then use other CRUD endpoints.

4. **Upload Documents**: Attach files to cases using `POST /api/documents/upload`.

5. **Use AI Features**: For outcome prediction, provide case facts to `POST /api/predictions`.

6. **API Testing**: Use Swagger UI at `http://localhost:9090/swagger-ui.html` or tools like Postman.

### Example API Call (cURL)
```bash
# Login
curl -X POST http://localhost:9090/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"user@example.com","password":"password"}'

# Create Case (replace TOKEN with actual token)
curl -X POST http://localhost:9090/api/cases \
  -H "Authorization: Bearer TOKEN" \
  -H "Content-Type: application/json" \
  -d '{"title":"Sample Case","description":"Description","courtName":"Supreme Court"}'
```

---

## 📸 Screenshots or Demo

No screenshots available. For a demo, run the application and access Swagger UI for interactive testing of endpoints.

---

## 🔮 Future Improvements

- **Full AI Integration**: Replace placeholder logic in legal arguments, strategies, summarization, and precedents with Groq API or similar NLP models.
- **Enhanced Summarization**: Implement advanced AI-based text summarization.
- **Legal Precedents Database**: Build a comprehensive precedents search with vector similarity.
- **Real-time Notifications**: Add WebSocket support for case updates.
- **Advanced Analytics**: Integrate machine learning for deeper verdict predictions and judge profiling.
- **Multi-language Support**: Add support for multiple languages in AI features.
- **Security Enhancements**: Implement OAuth2, rate limiting, and audit logging.
- **Frontend Integration**: Develop a React/Angular frontend for a complete application.
- **Testing**: Add comprehensive unit and integration tests.
- **Performance Optimization**: Implement caching (Redis) and database indexing improvements.
