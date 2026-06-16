# Financial Advisor Client Portfolio System

Full-stack interview project for a practical financial advisory workflow.

This repository is intentionally simple and explainable:

- `backend/` - Spring Boot 3, Java 21, REST APIs, MySQL, MongoDB
- `frontend/` - Nuxt 3, Vue 3 Composition API, TypeScript
- `docker-compose.yml` - local MySQL and MongoDB

## Current Status

Implemented so far:

- Client CRUD
- Risk profile storage in MySQL
- Portfolio and holdings storage in MySQL
- Advisor notes storage in MongoDB
- Dashboard summary API
- Validation and global exception handling
- Transactional service methods
- Seed sample data at startup
- Responsive Nuxt frontend for dashboard, client list, and client detail workflows

## Prerequisites

- JDK 21
- Maven 3.9+
- Node.js 22+
- Docker Desktop, or local MySQL and MongoDB configured with matching credentials

## Run Databases

```bash
docker compose up -d
```

MySQL:

- Host: `localhost`
- Port: `3306`
- Database: `fin_advisor`
- User: `fin_user`
- Password: `fin_password`

MongoDB:

- Host: `localhost`
- Port: `27017`
- User: `root`
- Password: `root_password`

## Run Backend

```bash
cd backend
mvn spring-boot:run
```

Backend runs at:

```text
http://localhost:8080
```

## Run Frontend

Open a second terminal:

```bash
cd frontend
npm install
npm run dev
```

Frontend runs at:

```text
http://localhost:3000
```

If your backend runs elsewhere, create `frontend/.env`:

```bash
NUXT_PUBLIC_API_BASE=http://localhost:8080/api
```

## Test Key APIs

Dashboard:

```bash
curl http://localhost:8080/api/dashboard
```

List clients:

```bash
curl http://localhost:8080/api/clients
```

Client detail:

```bash
curl http://localhost:8080/api/clients/1
```

Create client:

```bash
curl -X POST http://localhost:8080/api/clients \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Aisha",
    "lastName": "Tan",
    "email": "aisha.tan@example.com",
    "phone": "+60123456789",
    "riskProfile": {
      "riskLevel": "MODERATE",
      "investmentGoal": "Education fund",
      "timeHorizonYears": 8
    }
  }'
```

Add holding:

```bash
curl -X POST http://localhost:8080/api/clients/1/holdings \
  -H "Content-Type: application/json" \
  -d '{
    "productName": "Global Equity Fund",
    "productType": "FUND",
    "marketValue": 25000,
    "allocationPercentage": 25
  }'
```

Add advisor note:

```bash
curl -X POST http://localhost:8080/api/clients/1/notes \
  -H "Content-Type: application/json" \
  -d '{ "content": "Client prefers diversified income strategy." }'
```

## Interview Explanation

The backend uses a layered Spring Boot architecture:

- `controller` exposes REST endpoints
- `service` owns business logic and transaction boundaries
- `repository` handles MySQL and MongoDB persistence
- `entity` models relational tables
- `document` models MongoDB advisor notes
- `dto` keeps API contracts separate from database models
- `exception` centralizes API error responses

MySQL stores structured financial advisory data because clients, risk profiles, portfolios, and holdings have clear relational links. MongoDB stores advisor notes because notes are document-like, can grow over time, and may later support flexible metadata without changing relational schema.

The frontend uses Nuxt pages for route-level workflows and small reusable components for client forms, portfolio tables, advisor notes, and dashboard cards. The API contract is typed in `frontend/types/api.ts`, keeping backend DTOs and frontend payloads easy to compare during an interview walkthrough.
