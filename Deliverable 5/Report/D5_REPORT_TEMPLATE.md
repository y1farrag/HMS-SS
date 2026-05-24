# Hospital Management System - Deliverable 5
## Service-Oriented Software Engineering

**Course:** SW311 - Software Design and Development
**Semester:** Spring 2026
**Deadline:** Saturday 16th May, 2026 at 11:59 PM

**Group Members:**
- Adham Sobhy (Leader)
- Andrew [Lastname]
- Yassin [Lastname]
- Maged [Lastname]

---

## Table of Contents

1. [Service Engineering Process](#1-service-engineering-process)
2. [API Design](#2-api-design)
3. [Service Composition](#3-service-composition)
4. [Testing](#4-testing)
5. [API Documentation (OpenAPI)](#5-api-documentation-openapi)
6. [Implementation](#6-implementation)
7. [Assumptions](#7-assumptions)
8. [Work Division](#8-work-division)

---

## 1. Service Engineering Process

### 1.1 Service Candidate Identification

[PLACEHOLDER - Adham: Add Patient Service justification]
[PLACEHOLDER - Andrew: Add Doctor Service justification]
[PLACEHOLDER - Maged: Add Appointment Service justification]

#### Service Classification Table

| Service | Type | Justification |
|---------|------|---------------|
| Patient Service | [Business/Utility/Coordination] | [PLACEHOLDER] |
| Doctor Service | [Business/Utility/Coordination] | [PLACEHOLDER] |
| Appointment Service | [Business/Utility/Coordination] | [PLACEHOLDER] |

### 1.2 Service Requirements Specification

#### Patient Service Requirements (Adham - A2)

**Functional Requirements:**
| ID | Requirement | Priority |
|----|-------------|----------|
| FR-P1 | [PLACEHOLDER] | Must |
| FR-P2 | [PLACEHOLDER] | Must |
| FR-P3 | [PLACEHOLDER] | Should |

**Non-Functional Requirements:**
| ID | Requirement | Target |
|----|-------------|--------|
| NFR-P1 | [PLACEHOLDER] | [VALUE] |
| NFR-P2 | [PLACEHOLDER] | [VALUE] |

**Inputs, Outputs, Constraints:**
- Input: [PLACEHOLDER]
- Output: [PLACEHOLDER]
- Constraints: [PLACEHOLDER]

#### Doctor Service Requirements (Andrew - B2)

[PLACEHOLDER - Copy same structure as above]

#### Appointment Service Requirements (Maged - M0)

[PLACEHOLDER - Copy same structure as above]

### 1.3 Service Interface Design

#### REST API Endpoints Summary

| Service | Endpoint | Method | Description |
|---------|----------|--------|-------------|
| Patient | /api/patients | GET | Get all patients |
| Patient | /api/patients/{id} | GET | Get patient by ID |
| Patient | /api/patients | POST | Create patient |
| Patient | /api/patients/{id} | PUT | Update patient |
| Patient | /api/patients/{id} | DELETE | Delete patient |
| Doctor | /api/doctors | GET | Get all doctors |
| Doctor | /api/doctors/{id} | GET | Get doctor by ID |
| Doctor | /api/doctors | POST | Create doctor |
| Doctor | /api/doctors/{id} | PUT | Update doctor |
| Doctor | /api/doctors/{id} | DELETE | Delete doctor |
| Appointment | /api/appointments | GET | Get all appointments |
| Appointment | /api/appointments/{id} | GET | Get appointment by ID |
| Appointment | /api/appointments | POST | Create appointment |
| Appointment | /api/appointments/{id} | PUT | Update appointment |
| Appointment | /api/appointments/{id} | DELETE | Delete appointment |
| Composite | /api/composite/book-appointment | POST | Book appointment (composite) |

---

## 2. API Design

### 2.1 Resources and Endpoints

[PLACEHOLDER - Describe each resource and its fields]

### 2.2 HTTP Methods Mapping

[PLACEHOLDER - Explain REST principles used, why each method was chosen]

---

## 3. Service Composition

### 3.1 Composite Service Description

**Service Name:** Book Appointment

**Description:** [PLACEHOLDER - Andrew B5]

**Orchestrated Services:**
1. Patient Service (validate patient)
2. Doctor Service (validate doctor)
3. Appointment Service (create appointment)

### 3.2 Workflow

```
[PLACEHOLDER - Add workflow diagram or sequence description]

Step 1: Receive booking request (patientId, doctorId, date, timeSlot)
Step 2: Validate patient exists (GET /api/patients/{id})
Step 3: Validate doctor exists (GET /api/doctors/{id})
Step 4: Create appointment (POST /api/appointments)
Step 5: Return combined response with all details
```

### 3.3 Implementation Notes

[PLACEHOLDER - Andrew B4: Explain implementation choices]

---

## 4. Testing

### 4.1 GET API Tests (Adham - A3)

[PLACEHOLDER - Insert Postman screenshots]

**Test Case 1: GET /api/patients**
- Expected: 200 OK, list of patients
- Actual: [PLACEHOLDER]
- Screenshot: [INSERT HERE]

**Test Case 2: GET /api/patients/{id}**
- Expected: 200 OK, single patient
- Actual: [PLACEHOLDER]
- Screenshot: [INSERT HERE]

### 4.2 POST API Tests (Andrew - B3)

[PLACEHOLDER - Insert Postman screenshots]

### 4.3 PUT API Tests (Yassin - Y2)

[PLACEHOLDER - Insert Postman screenshots]

### 4.4 DELETE API Tests (Maged - M1)

[PLACEHOLDER - Insert Postman screenshots]

### 4.5 Composite Service Test (Andrew - B4)

[PLACEHOLDER - Insert Postman screenshot of /api/composite/book-appointment]

### 4.6 Error Handling Tests (Yassin - Y3)

[PLACEHOLDER - Insert screenshots of 404, 400, 409 errors]

---

## 5. API Documentation (OpenAPI)

### 5.1 OpenAPI Specification Overview

[PLACEHOLDER - Maged M4: Explain structure]

### 5.2 YAML Snippet

```yaml
[PLACEHOLDER - Maged M2: Insert key parts of openapi.yaml]
```

### 5.3 How to Use

[PLACEHOLDER - Instructions for testing with Swagger UI or Postman]

---

## 6. Implementation

### 6.1 Technology Stack

| Component | Technology | Version |
|-----------|------------|---------|
| Framework | Spring Boot | 3.2.5 |
| Language | Java | 17 |
| Database | H2 (in-memory) | - |
| Build Tool | Maven | 3.9.6 |
| Validation | Jakarta Bean Validation | - |
| Utilities | Lombok | - |

### 6.2 Project Structure

```
src/main/java/com/mycompany/hms/
├── controller/     # REST controllers
├── service/       # Business logic
├── repository/    # Data access
├── model/         # JPA entities
├── dto/           # Data transfer objects
├── exception/     # Custom exceptions + handler
└── config/        # Configuration (data init)
```

### 6.3 Layered Architecture

[PLACEHOLDER - Explain 3-tier architecture: Controller → Service → Repository]

---

## 7. Assumptions

[PLACEHOLDER - B1: List all assumptions made]

1. H2 in-memory database is sufficient (no external DB needed)
2. All IDs are auto-generated (Long)
3. Email uniqueness is enforced at application level
4. Dates are stored as strings (YYYY-MM-DD)
5. [ADD MORE AS NEEDED]

---

## 8. Work Division

| Member | Tasks | Code Files | Report Sections |
|--------|-------|------------|-----------------|
| Adham | A0, A1, A2, A3, A4, A5 | PatientController, PatientService, PatientServiceImpl | Service Engineering, Final Assembly |
| Andrew | B0, B1, B2, B3, B4, B5 | DoctorController, DoctorService, DoctorServiceImpl, CompositeController | Composition, Jira |
| Yassin | Y0, Y1, Y2, Y3, Y4 | GlobalExceptionHandler, DataInitializer | Testing, Infrastructure |
| Maged | M0, M1, M2, M3, M4 | - (DELETE in controllers) | OpenAPI, Requirements |

---

## Appendix A: Jira Screenshots

[PLACEHOLDER - Andrew B0: Insert Jira board screenshots]

## Appendix B: Complete OpenAPI YAML

[PLACEHOLDER - Maged M2: Full openapi.yaml]

## Appendix C: Evidence Folder Contents

[PLACEHOLDER - List all screenshots and files in Evidence folder]

---

**End of Report**
