# JurisAI API Documentation

## Overview
JurisAI is a Spring Boot-based backend for AI-powered legal case analysis. This documentation covers all REST API endpoints, including authentication, case management, AI features, and document handling.

**Base URL**: `http://localhost:9090`  
**Authentication**: JWT-based. Use `Authorization: Bearer <access_token>` for protected endpoints. Obtain token via `/auth/login`.

## Authentication Endpoints

### 1. User Signup
- **Endpoint**: `POST /auth/signup`
- **Description**: Register a new user.
- **Headers**: `Content-Type: application/json`
- **Body**:
  ```json
  {
    "name": "John Doe",
    "email": "john@example.com",
    "password": "password123",
    "roles": ["USER"]  // Optional, defaults to ["USER"]
  }
  ```
- **Response**: `201 Created`
  ```json
  {
    "id": 1,
    "name": "John Doe",
    "email": "john@example.com",
    "roles": ["USER"]
  }
  ```

### 2. User Login
- **Endpoint**: `POST /auth/login`
- **Description**: Authenticate user and get tokens.
- **Headers**: `Content-Type: application/json`
- **Body**:
  ```json
  {
    "email": "john@example.com",
    "password": "password123"
  }
  ```
- **Response**: `200 OK`
  ```json
  {
    "accessToken": "jwt_access_token_here"
  }
  ```
  - Refresh token is set in HttpOnly cookie named "refreshToken".

### 3. Refresh Token
- **Endpoint**: `POST /auth/refresh`
- **Description**: Refresh access token using refresh token from cookie.
- **Headers**: None
- **Body**: None
- **Cookies**: `refreshToken` (set from login)
- **Response**: `200 OK`
  ```json
  {
    "accessToken": "new_jwt_access_token"
  }
  ```

## Legal Case Management

### 4. Create Case
- **Endpoint**: `POST /api/cases`
- **Description**: Create a new legal case.
- **Headers**: `Authorization: Bearer <token>`, `Content-Type: application/json`
- **Body**:
  ```json
  {
    "title": "Case Title",
    "description": "Case description",
    "courtName": "Supreme Court",
    "judge": "Judge Name",
    "lawyersInvolved": ["Lawyer1", "Lawyer2"],
    "caseStatus": "Ongoing",
    "filedDate": "2024-01-01",
    "verdictDate": "2024-12-31"
  }
  ```
- **Response**: `200 OK` (LegalCaseResponseDto)

### 5. Get All Cases
- **Endpoint**: `GET /api/cases`
- **Description**: Retrieve all legal cases.
- **Headers**: `Authorization: Bearer <token>`
- **Body**: None
- **Response**: `200 OK` (List of LegalCaseResponseDto)

### 6. Get Case by ID
- **Endpoint**: `GET /api/cases/{id}`
- **Description**: Retrieve a specific case.
- **Headers**: `Authorization: Bearer <token>`
- **Body**: None
- **Response**: `200 OK` (LegalCaseResponseDto)

### 7. Update Case
- **Endpoint**: `PUT /api/cases/{id}`
- **Description**: Update an existing case.
- **Headers**: `Authorization: Bearer <token>`, `Content-Type: application/json`
- **Body**: Partial LegalCaseRequestDto (fields to update)
- **Response**: `200 OK` (LegalCaseResponseDto)

### 8. Delete Case
- **Endpoint**: `DELETE /api/cases/{id}`
- **Description**: Delete a case.
- **Headers**: `Authorization: Bearer <token>`
- **Body**: None
- **Response**: `200 OK` (ApiResponse<String>)

### 9. Search Cases
- **Endpoint**: `GET /api/cases/search?keyword={keyword}`
- **Description**: Search cases by keyword in title/description.
- **Headers**: `Authorization: Bearer <token>`
- **Body**: None
- **Response**: `200 OK` (List of LegalCaseDto)

### 10. Filter Cases
- **Endpoint**: `GET /api/cases/filter?courtName={court}&caseStatus={status}&filedDate={date}`
- **Description**: Filter cases by parameters.
- **Headers**: `Authorization: Bearer <token>`
- **Body**: None
- **Response**: `200 OK` (List of LegalCaseDto)

## Case Outcome Prediction

### 11. Predict Outcome
- **Endpoint**: `POST /api/predictions`
- **Description**: Predict case outcome using AI.
- **Headers**: `Authorization: Bearer <token>`, `Content-Type: application/json`
- **Body**:
  ```json
  {
    "caseId": 1,
    "caseFactsSummary": "Summary of case facts"
  }
  ```
- **Response**: `200 OK` (CaseOutcomePredictionResponseDto)

### 12. Get Prediction by Case ID
- **Endpoint**: `GET /api/predictions/{caseId}`
- **Description**: Get prediction for a case.
- **Headers**: `Authorization: Bearer <token>`
- **Body**: None
- **Response**: `200 OK` (CaseOutcomePredictionResponseDto)

## Document Management

### 13. Upload Document
- **Endpoint**: `POST /api/documents/upload`
- **Description**: Upload a document file.
- **Headers**: `Authorization: Bearer <token>`
- **Body**: Form-data: `file` (MultipartFile), `caseId` (optional Long)
- **Response**: `200 OK` (DocumentUploadResponseDto)

### 14. Get All Documents
- **Endpoint**: `GET /api/documents`
- **Description**: List all documents.
- **Headers**: `Authorization: Bearer <token>`
- **Body**: None
- **Response**: `200 OK` (List of DocumentInfoDto)

### 15. Download Document
- **Endpoint**: `GET /api/documents/{id}/download`
- **Description**: Download a document.
- **Headers**: `Authorization: Bearer <token>`
- **Body**: None
- **Response**: `200 OK` (File download)

### 16. Delete Document
- **Endpoint**: `DELETE /api/documents/{id}`
- **Description**: Delete a document.
- **Headers**: `Authorization: Bearer <token>`
- **Body**: None
- **Response**: `200 OK` (ApiResponse<String>)

## Case Timeline Events

### 17. Create Timeline Event
- **Endpoint**: `POST /api/timeline-events`
- **Description**: Add a timeline event to a case.
- **Headers**: `Authorization: Bearer <token>`, `Content-Type: application/json`
- **Body**:
  ```json
  {
    "caseId": 1,
    "eventTitle": "Hearing",
    "description": "Court hearing",
    "eventDate": "2024-05-01"
  }
  ```
- **Response**: `200 OK` (CaseTimelineEventResponseDto)

### 18. Get Events by Case
- **Endpoint**: `GET /api/timeline-events/case/{caseId}`
- **Description**: Get timeline events for a case.
- **Headers**: `Authorization: Bearer <token>`
- **Body**: None
- **Response**: `200 OK` (List of CaseTimelineEventResponseDto)

### 19. Update Timeline Event
- **Endpoint**: `PUT /api/timeline-events/{eventId}`
- **Description**: Update an event.
- **Headers**: `Authorization: Bearer <token>`, `Content-Type: application/json`
- **Body**: Partial CaseTimelineEventRequestDto
- **Response**: `200 OK` (ApiResponse<CaseTimelineEventResponseDto>)

### 20. Delete Timeline Event
- **Endpoint**: `DELETE /api/timeline-events/{eventId}`
- **Description**: Delete an event.
- **Headers**: `Authorization: Bearer <token>`
- **Body**: None
- **Response**: `200 OK` (ApiResponse<String>)

## Judge Profiling

### 21. Get Judge Profile
- **Endpoint**: `GET /api/judge-profiling/{judgeName}`
- **Description**: Analyze judge's profile and patterns.
- **Headers**: `Authorization: Bearer <token>`
- **Body**: None
- **Response**: `200 OK` (JudgeProfileDto)

## Legal Arguments

### 22. Generate Legal Arguments
- **Endpoint**: `POST /api/legal-arguments`
- **Description**: Generate AI-powered legal arguments.
- **Headers**: `Authorization: Bearer <token>`, `Content-Type: application/json`
- **Body**:
  ```json
  {
    "issue": "Contract Breach",
    "caseType": "Civil",
    "facts": "Case facts",
    "jurisdiction": "State",
    "precedentCaseIds": ["id1", "id2"]
  }
  ```
- **Response**: `200 OK` (LegalArgumentResponseDto)

## Legal Precedents

### 23. Find Relevant Precedents
- **Endpoint**: `POST /api/legal-precedents`
- **Description**: Find relevant legal precedents.
- **Headers**: `Authorization: Bearer <token>`, `Content-Type: application/json`
- **Body**:
  ```json
  {
    "caseId": 1,
    "legalIssue": "Property Dispute"
  }
  ```
- **Response**: `200 OK` (ApiResponse<LegalPrecedentResponseDto>)

## Legal Strategies

### 24. Recommend Strategies
- **Endpoint**: `POST /api/strategies/recommend`
- **Description**: Recommend legal strategies.
- **Headers**: `Authorization: Bearer <token>`, `Content-Type: application/json`
- **Body**:
  ```json
  {
    "caseId": 1,
    "legalIssue": "Property Dispute"
  }
  ```
- **Response**: `200 OK` (ApiResponse<LegalStrategyResponseDto>)

## Text Summarizer

### 25. Summarize Text
- **Endpoint**: `POST /api/summarizer`
- **Description**: Summarize legal text.
- **Headers**: `Authorization: Bearer <token>`, `Content-Type: application/json`
- **Body**:
  ```json
  {
    "text": "Long text to summarize"
  }
  ```
- **Response**: `200 OK` (SummarizeResponseDto)

## Verdict Analysis

### 26. Analyze Verdict
- **Endpoint**: `POST /api/verdict-analysis`
- **Description**: Analyze court verdicts.
- **Headers**: `Authorization: Bearer <token>`, `Content-Type: application/json`
- **Body**:
  ```json
  {
    "caseId": 1
  }
  ```
- **Response**: `200 OK` (VerdictAnalysisResponseDto)

## Error Responses
- `400 Bad Request`: Validation errors
- `401 Unauthorized`: Invalid/missing token
- `404 Not Found`: Resource not found
- `500 Internal Server Error`: Server errors

## Notes
- All dates in `YYYY-MM-DD` format.
- Roles: USER, LAWYER, JUDGE, ADMIN.
- AI endpoints use Groq API for NLP tasks.
- Swagger UI: `http://localhost:9090/swagger-ui.html`