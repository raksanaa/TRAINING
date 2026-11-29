# Clinic Management System

A beginner-friendly REST API project built with **Maven, Java 21, Spring Boot, Spring Data JPA, MySQL and Spring Security HTTP Basic**.

## Features
- Patient CRUD
- Doctor CRUD
- Appointment CRUD
- HTTP Basic authentication on every API
- MySQL persistence through Spring Data JPA
- JSON requests and responses for Postman

## 1. Requirements
- JDK 21
- IntelliJ IDEA
- MySQL Server and MySQL Workbench
- Postman
- Internet connection on the first Maven build (to download dependencies)

## 2. Create the database in MySQL Workbench
Open a SQL tab and run:

```sql
CREATE DATABASE clinic_db;
USE clinic_db;
```

Hibernate creates the `patients`, `doctors` and `appointments` tables automatically when the application starts.

## 3. Configure your MySQL password
Open `src/main/resources/application.properties` and replace:

```properties
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

with the password for your local MySQL `root` account. If your MySQL username is not `root`, change `spring.datasource.username` too.

## 4. Open in IntelliJ
1. Extract the ZIP file.
2. IntelliJ -> **File -> Open**.
3. Select the extracted `ClinicManagementSystem` folder (the folder containing `pom.xml`).
4. If prompted, choose **Open as Project** and trust the project.
5. Set Project SDK to **JDK 21**: File -> Project Structure -> Project.
6. Set the Maven importer JDK to 21 if needed: Settings -> Build, Execution, Deployment -> Build Tools -> Maven.
7. Wait for Maven to download dependencies.
8. Run `ClinicManagementSystemApplication`.

You can also run from the project folder in a terminal:

```bash
mvn clean spring-boot:run
```

## 5. Postman authentication
For every request:
1. Select the **Authorization** tab.
2. Type: **Basic Auth**.
3. Username: `clinicadmin`
4. Password: `clinic123`
5. For POST and PUT, choose **Body -> raw -> JSON** and set `Content-Type: application/json`.

These are starter credentials for local learning only. Change them before using this outside a local practice environment.

Base URL: `http://localhost:8080`

## 6. Patient API

| Operation | Method | URL |
|---|---|---|
| Create patient | POST | `/api/patients` |
| Get all patients | GET | `/api/patients` |
| Get patient by ID | GET | `/api/patients/1` |
| Update patient | PUT | `/api/patients/1` |
| Delete patient | DELETE | `/api/patients/1` |

POST `/api/patients` example:

```json
{
  "name": "Arun Kumar",
  "age": 28,
  "gender": "Male",
  "phone": "9876543210",
  "email": "arun@example.com",
  "address": "Coimbatore"
}
```

PUT uses the same JSON structure. The ID comes from the URL.

## 7. Doctor API

| Operation | Method | URL |
|---|---|---|
| Create doctor | POST | `/api/doctors` |
| Get all doctors | GET | `/api/doctors` |
| Get doctor by ID | GET | `/api/doctors/1` |
| Update doctor | PUT | `/api/doctors/1` |
| Delete doctor | DELETE | `/api/doctors/1` |

POST `/api/doctors` example:

```json
{
  "name": "Dr. Meena",
  "specialization": "Dermatology",
  "phone": "9876501234",
  "email": "meena@clinic.com"
}
```

## 8. Appointment API

| Operation | Method | URL |
|---|---|---|
| Create appointment | POST | `/api/appointments` |
| Get all appointments | GET | `/api/appointments` |
| Get appointment by ID | GET | `/api/appointments/1` |
| Update appointment | PUT | `/api/appointments/1` |
| Delete appointment | DELETE | `/api/appointments/1` |

POST `/api/appointments` example (create the patient and doctor first):

```json
{
  "patientId": 1,
  "doctorId": 1,
  "appointmentDate": "2026-12-01",
  "appointmentTime": "10:30:00",
  "reason": "General check-up",
  "status": "BOOKED"
}
```

`patientId` and `doctorId` are stored as IDs in this starter version. The API does not yet enforce foreign-key relationships or check that those IDs exist.

## 9. Common responses
- `200 OK`: successful GET or update
- `201 Created`: successful create
- `204 No Content`: successful delete
- `401 Unauthorized`: missing or incorrect Basic Auth credentials
- `404 Not Found`: requested record does not exist
- `400 Bad Request`: invalid JSON or validation failure

## 10. Security note
The configuration disables CSRF because this is a stateless REST API and enables HTTP Basic authentication. The user is held in memory, not in MySQL. This is suitable for a local classroom project, not a production authentication design.
