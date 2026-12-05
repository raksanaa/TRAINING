# Multi-Tenant SaaS Platform - LLD (Java)

A beginner-friendly, console-based Low-Level Design example.

## Requirements
- Java 21 (Java 17+ should also work)
- IntelliJ IDEA, Eclipse, or VS Code

## Run in IntelliJ IDEA
1. Extract the ZIP file.
2. Open the `MultiTenantSaaSLLD` folder.
3. Open `src/Main.java`.
4. Run the `Main` class.

## Run from terminal
Open a terminal inside the project folder:

```bash
javac -d out src/Main.java
java -cp out Main
```

## What is multi-tenancy?
A SaaS application is used by multiple organizations through the same application.
Each organization is called a **tenant**. The application must keep each tenant's
data separate so one company cannot view another company's private data.

## Main classes
- `Tenant`: represents a company using the application.
- `AppUser`: represents a user and stores that user's tenant ID and role.
- `Project`: represents tenant-owned data; every project has a tenant ID.
- `SaaSRepository`: stores sample tenants, users and projects.
- `SaaSService`: contains business logic and checks tenant access.
- `Main`: creates sample data and demonstrates the workflow.

## Concepts demonstrated
1. Two companies use the same application.
2. Each user is associated with a tenant.
3. An ADMIN can create projects for their own tenant.
4. Users can view only projects belonging to their tenant.
5. Accessing another tenant's project is denied.

## Important note
This is an in-memory learning example. It does not include a database, real login,
password security, web APIs, or production-grade authorization. In a real system,
tenant identity must come from a trusted authenticated session/token, and tenant
filters must also be enforced at the database/repository layer. Never trust a
tenant ID supplied directly by a client.
