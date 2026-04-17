# JurisAI Agent Guidelines

## Architecture Overview
- **Layered Structure**: Controllers (`controller/`) handle REST APIs, Services (`service/`) contain business logic, Repositories (`repository/`) manage data access. Entities (`entities/`) define DB models, DTOs (`dtos/`) for API payloads.
- **Data Flow**: API requests → Controllers → Services (using ModelMapper for DTO-Entity conversion) → Repositories → MySQL DB.
- **Security**: JWT-based auth via Spring Security; access tokens in response body, refresh tokens in HttpOnly cookies. Roles enum defines user permissions.
- **AI Modules**: Prediction services (e.g., `CaseOutcomesPredictionService`) use placeholder logic; integrate external AI APIs (e.g., OpenAI) for real NLP tasks.

## Key Patterns
- **Lombok Usage**: Entities and DTOs use `@Getter`, `@Setter`, `@NoArgsConstructor`, `@AllArgsConstructor`, `@Builder`. Controllers/Services use `@RequiredArgsConstructor`, `@Slf4j`.
- **DTO Mapping**: Use ModelMapper for conversions (e.g., `modelMapper.map(entity, Dto.class)`). Avoid manual mapping.
- **Exception Handling**: Throw custom exceptions like `ResourceNotFoundException`; handled globally in `GlobalExceptionHandler` returning `ApiResponse<ApiError>`.
- **DB Queries**: Use JPQL for filters, native MySQL queries for full-text search (e.g., `MATCH AGAINST` in `LegalCaseRepository`).
- **Validation**: Apply `@Valid` on request DTOs; handled in `GlobalExceptionHandler` for `MethodArgumentNotValidException`.

## Developer Workflows
- **Build**: `./mvnw clean install` (downloads deps, compiles, tests).
- **Run**: `./mvnw spring-boot:run` (starts on port 9090 from `application.yml`).
- **Test**: `./mvnw test` (runs JUnit tests).
- **Debug**: Attach debugger to port 9090; enable SQL logging via `spring.jpa.show-sql=true` in `application.yml`.
- **Containerize**: `docker build -t jurisai .` then `docker run -p 9090:9090 jurisai` (requires MySQL container).

## Conventions
- **Package Naming**: `com.company.LawGenAI.{layer}` (e.g., `controller`, `service`).
- **API Endpoints**: Prefixed `/api/` (e.g., `/api/cases`); use `@RequestMapping` at class level.
- **Entity Indexes**: Add `@Index` on frequently queried columns (e.g., title, description in `LegalCase`).
- **File Uploads**: Store in `uploads/` directory (configured in `application.yml`); handle via `DocumentController`.
- **Dependencies**: MySQL connector for DB; JJWT for tokens; SpringDoc for OpenAPI docs at `/swagger-ui.html`.

## References
- Config: `application.yml` (DB, JWT, uploads).
- Main: `LawGenAIApplication.java`.
- Example Controller: `LegalCaseController.java` (CRUD with search/filter).
- Example Service: `LegalCaseService.java` (ModelMapper usage).
- Example Entity: `LegalCase.java` (Lombok, indexes).</content>
<parameter name="filePath">D:\Projects\springboot\LawGenAI\AGENTS.md
