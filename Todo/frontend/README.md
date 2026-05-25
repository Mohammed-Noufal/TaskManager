# Todo Frontend

React + Vite UI for the Spring Boot Todo API.

## Prerequisites

- [Node.js](https://nodejs.org/) 18+
- Backend running on **http://localhost:8081** (see parent `Todo` project)
- MySQL database configured in `application.properties`

## Quick start

```bash
cd Todo/frontend
npm install
npm run dev
```

Open **http://localhost:5173**

1. **Register** a new account at `/register`
2. **Sign in** at `/login`
3. Create, complete, edit, and delete todos

## Scripts

| Command        | Description                    |
|----------------|--------------------------------|
| `npm run dev`  | Dev server with API proxy      |
| `npm run build`| Production build to `dist/`    |
| `npm run preview` | Preview production build  |

## API proxy

During development, Vite proxies `/api` and `/auth` to `http://localhost:8081`, so you do not need CORS workarounds in the browser.

For a production build served separately from the backend, set:

```
VITE_API_BASE_URL=http://localhost:8081
```

in `.env` before `npm run build`.

## Backend

From the `Todo` directory (Java project root):

```bash
./mvnw spring-boot:run
```

Or on Windows:

```bash
mvnw.cmd spring-boot:run
```
