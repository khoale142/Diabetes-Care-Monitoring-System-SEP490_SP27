# Diabetes Care Monitoring System (DCMS)

A single repository for the DCMS capstone.

## Repository layout

- BE/ — NestJS + Node.js + TypeScript REST API.
- FE/ — Next.js + React + TypeScript web application.
- doc/ — architecture, setup, and development notes.

The future Flutter client will use the same REST API. Bluetooth device access belongs to that mobile client; the web application and API will receive and store readings sent by the client.

See doc/DEVELOPMENT.md for setup commands and folder/module conventions. Add features gradually; keep one example Auth feature as the pattern until the team agrees on a module structure.
