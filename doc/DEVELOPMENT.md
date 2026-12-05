# Development guide

## Technology

- FE: Next.js + React + TypeScript.
- BE: NestJS + Node.js + TypeScript, REST API.
- Database planned in the proposal: PostgreSQL.
- Future mobile client: Flutter, consuming the same BE API.
- Flutter owns BLE access to Accu-Chek. It submits readings to BE; FE displays synchronized data.

## Initial structure

Diabetes Care Monitoring System/
  BE/src/modules/auth/       one example feature module
  FE/src/app/                 routes and layouts
  FE/src/components/          reusable UI
  FE/src/features/auth/       feature-owned UI and client logic
  FE/src/lib/                 shared helpers and API client
  doc/                        project documentation

## Add a backend feature

Create one folder under BE/src/modules/<feature> and keep its controller, service, module, DTOs, and feature-owned types together. The controller handles HTTP input/output; the service holds business rules; DTOs validate incoming data. Register the feature module once in BE/src/app.module.ts. Do not create empty folders for every planned feature ahead of implementation.

When a feature grows, split it into subfolders such as dto/, entities/, or policies/ only when there is real code to place there. Keep authentication and authorization checks in the backend; never trust a role or patient ID from a client without checking it.

## Add a frontend feature

Create FE/src/features/<feature> when implementing it. Keep its components, hooks, schemas, and API calls together. Put reusable UI in FE/src/components, route entry points in FE/src/app, and shared infrastructure such as the API client in FE/src/lib. FE checks improve usability; BE remains the authority for permissions and validation.

## Local setup

Install a current Node.js LTS release, then:

1. Copy FE/.env.example to FE/.env.local and BE/.env.example to BE/.env.
2. In BE, run npm install, then npm run start:dev.
3. In FE, run npm install, then npm run dev.
4. Open http://localhost:3000. The API scaffold listens on http://localhost:3001/api.

The example Auth endpoint is GET /api/auth/status. It only confirms the module is wired; it is not real login or authorization.

## Database and scope

Add PostgreSQL access when implementing the first persisted workflow. Decide and document the ORM and migration commands at that point. Start with one complete workflow (patient submits a glucose reading, BE validates and stores it, FE shows history), then add feature modules as needed.

## mySugr reference

doc/mysugr-reference contains selected files from the decompiled app tree for study. It is not imported into BE or FE. The original APK binary was not present in the provided tree.
