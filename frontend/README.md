# Frontend

Nuxt 3 frontend for the Financial Advisor Client Portfolio System.

## Run

Install dependencies:

```bash
npm install
```

Start the dev server:

```bash
npm run dev
```

Frontend runs at:

```text
http://localhost:3000
```

The frontend calls the backend at `http://localhost:8080/api` by default.

To override it, create `.env`:

```bash
NUXT_PUBLIC_API_BASE=http://localhost:8080/api
```

