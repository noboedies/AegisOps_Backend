# AegisOps Backend

AegisOps is an AI-powered Incident Management and Root Cause Analysis
platform. This repository contains the **Spring Boot REST API and
business logic** currently being developed for the application.

## Current Status

The backend foundation includes user registration and login,
persistence, and Project Manager registration.

Implemented or established so far: - REST API endpoints built with
Spring Boot - User registration and login workflows - MySQL persistence
through Spring Data JPA - Entity, request DTO, response DTO, service,
and repository layers - BCrypt password hashing and password
verification - User lookup by email or username - Project Manager
registration API tested with Postman - Entity-based organizational
hierarchy planned for Users, Project Managers, Team Leads, and
Developers

## Technology Stack

-   Java
-   Spring Boot
-   Spring Web / REST APIs
-   Spring Data JPA
-   MySQL
-   Spring Security Crypto / `BCryptPasswordEncoder`
-   Jakarta Validation (where configured)
-   Lombok
-   Maven
-   Postman for API testing

## Port and Frontend

-   **Backend:** `http://localhost:2921`
-   **Frontend:** `http://localhost:2922`

The frontend uses `RestTemplate` to call backend endpoints. Start the
backend before testing frontend flows that depend on it.

## API Endpoints

The exact full URL depends on the class-level `@RequestMapping` on each
controller. Confirm the mappings in the source code before testing.

  ----------------------------------------------------------------------------
Endpoint mapping        Method                  Purpose
  ----------------------- ----------------------- ----------------------------
`/user/login`           POST                    Accepts login credentials
and returns a user response
DTO when valid

`/addPm`                POST                    Registers a Project Manager,
if this mapping is declared
without a class-level prefix

`/user/addPm`           POST                    Project Manager registration
if the controller has
`@RequestMapping("/user")`
  ----------------------------------------------------------------------------

If the login endpoint accepts `@RequestBody UserLoginDto`, send JSON. If
it accepts `@RequestParam`, send form parameters. The frontend and
backend request formats must match.

### Example: Project Manager Registration

Use Postman with **POST**, the correct URL based on the controller
mapping, and `Content-Type: application/json`.

``` json
{
  "name": "Rahul Sharma",
  "username": "rahul_pm",
  "email": "rahul.pm@example.com",
  "phone": "9876543210",
  "password": "Test@123",
  "empId": "PM1001",
  "status": "Active"
}
```

Expected successful status: `201 Created`, assuming the service
completes registration and returns a response DTO.

Use unique email, username, and employee ID values for repeated tests if
the application enforces uniqueness.

## Authentication and Password Handling

-   Registration should hash passwords with `BCryptPasswordEncoder`
    before saving them.
-   Login should compare the submitted raw password with the stored hash
    using `bcrypt.matches(rawPassword, storedHash)`.
-   Never return the persistence entity if it exposes the password hash;
    return a response DTO that excludes credentials.
-   Invalid credentials should produce an appropriate `401 Unauthorized`
    response.
-   Keep raw passwords out of logs and URLs. Prefer a POST request body
    and use HTTPS in production.

## Data and Architecture

The application uses a layered structure: - **Controller:** receives
HTTP requests and returns responses - **DTO:** defines request and
response payloads - **Service:** contains business logic -
**Repository:** accesses the database - **Entity:** represents persisted
data - **Mapper/helper classes:** convert between entities and DTOs
where used

The planned organizational hierarchy is:

``` text
User
└── ProjectManager
    └── TeamLead
        └── Developer
```

The intended authorization approach is based on entity relationships and
ownership rather than relying only on a simple role check. Implement and
test these relationship checks before treating them as production-ready
authorization.

## Running the Backend

1.  Configure the MySQL connection in the backend's application
    configuration.
2.  Ensure the database server is running and the configured database
    exists.
3.  Open the backend project in IntelliJ IDEA or another Java IDE.
4.  Confirm the application is configured to use port `2921`.
5.  Run the Spring Boot application.
6.  Test endpoints with Postman.

Do not commit database passwords, API keys, or other secrets. Prefer
environment variables or a local, untracked configuration file for
sensitive settings.

## Current Development Scope

The current focus is the secure account and organizational foundation.
The broader product vision includes incident management, AI-assisted
investigation, root-cause analysis, log analysis, remediation
suggestions, RAG-based retrieval, and automated postmortem generation.
These are planned capabilities and should only be marked complete once
implemented and verified.
~~~~