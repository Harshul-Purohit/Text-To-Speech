# Text-to-Speech (TTS) Web Application

A full-stack Text-to-Speech web application built with **React.js (Vite + Tailwind CSS)**, **Spring Boot (Java)**, and **MongoDB**.

## Project Structure

```text
Text_To_Speech/
├── frontend/               # React + Vite + Tailwind CSS UI
├── backend/                # Spring Boot + Maven + MongoDB REST API
│   └── docs/               # Phase-by-phase learning documentation & PDFs
├── .gitignore
└── README.md
```

## Current Status: Phase 0 — Project Setup

Phase 0 establishes the complete project foundation:
- Responsive React UI shell (text input, character counter, clear button, language/voice selectors, placeholder audio player & download button)
- Frontend environment variable setup (`VITE_API_BASE_URL`)
- Spring Boot Maven backend skeleton with Web, Validation, and MongoDB starters
- CORS configuration and `/api/health` endpoint
- Environment-variable-based MongoDB configuration (no hardcoded secrets)

> **Note:** Actual speech synthesis, external TTS provider integration, database persistence/history, and audio downloads are planned for upcoming phases.

## Quick Start

### Prerequisites
- **Java:** JDK 21+ (tested on JDK 25 with `JAVA_HOME` configured)
- **Node.js:** v18+ (tested on v22.17.0) and npm
- **MongoDB:** Local MongoDB Community Server or MongoDB Atlas URI

### 1. Run the Backend
```powershell
cd backend
Copy-Item .env.example .env   # Add your MONGODB_URI inside .env
.\mvnw.cmd spring-boot:run
```
Backend runs on `http://localhost:8080` (health check: `GET http://localhost:8080/api/health`).

### 2. Run the Frontend
```powershell
cd frontend
Copy-Item .env.example .env
npm install
npm run dev
```
Frontend runs on `http://localhost:5173`.
