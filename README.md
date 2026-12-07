# Text-to-Speech Application

A modern web-based Text-to-Speech application that converts written text into natural-sounding speech. Users can enter text, select their preferred language and voice, generate audio, and listen to or download the generated speech.

The project is built using **React.js, Java Spring Boot, and MongoDB**, with a modular backend architecture designed for external Text-to-Speech API integration.

## Overview

The application aims to make text-to-speech conversion simple and accessible through a clean, responsive interface.

Users will be able to:
- Enter or paste text for speech conversion.
- Select a preferred language.
- Choose from available voice options.
- Generate speech from text.
- Play generated audio directly in the application.
- Download generated audio files.
- Access previous speech-generation records.

## Features

- **Text Input:** Enter or paste text for conversion.
- **Language Selection:** Choose from supported languages.
- **Voice Selection:** Select an available voice.
- **Speech Generation:** Convert text into audio using an external TTS provider.
- **Audio Playback:** Listen to generated speech within the application.
- **Audio Download:** Download generated audio files.
- **Speech History:** Maintain records of previous generations.
- **Input Validation:** Validate text and user inputs.
- **Error Handling:** Handle invalid requests and service errors.
- **Responsive UI:** Access the application across desktop and mobile devices.

*Note: Feature availability depends on the current implementation and integration status.*

## Technology Stack

| Category | Technologies |
|---|---|
| Frontend | React.js, JavaScript |
| Styling | Tailwind CSS |
| Icons | Lucide React |
| Backend | Java, Spring Boot |
| API Development | Spring Web, REST APIs |
| Validation | Spring Boot Validation |
| Database | MongoDB |
| Database Integration | Spring Data MongoDB |
| Build Tool | Maven |
| API Testing | Postman |
| Version Control | Git and GitHub |

## Project Architecture

The application follows a client-server architecture.

```text
          React Frontend
                |
                | HTTP Requests
                v
        Spring Boot Backend
                |
        +-------+--------+
        |       |        |
        v       v        v
   Controller Service  Configuration
                |
                v
        External TTS API
                |
                v
          Generated Audio
                |
                v
             MongoDB
        (Speech Metadata)
```

The backend follows a layered architecture to keep responsibilities separated:

- **Controller:** Handles incoming HTTP requests and responses.
- **Service:** Contains application business logic.
- **Repository:** Handles database operations.
- **Model:** Represents database documents.
- **DTO:** Defines API request and response structures.
- **Client:** Manages communication with external TTS services.
- **Config:** Maintains application configurations.
- **Exception:** Handles application errors.

## Project Structure

```text
tts-application/
│
├── frontend/
│   ├── public/
│   ├── src/
│   │   ├── assets/
│   │   ├── components/
│   │   ├── pages/
│   │   ├── services/
│   │   ├── App.jsx
│   │   ├── main.jsx
│   │   └── index.css
│   ├── package.json
│   └── vite.config.js
│
├── backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/tts/
│   │   │   └── resources/
│   │   └── test/
│   ├── docs/
│   ├── pom.xml
│   └── README.md
│
├── .gitignore
└── README.md
```

*The structure may evolve as application functionality is developed.*

## Getting Started

### Prerequisites

Make sure you have the following installed:

- Java JDK
- Maven
- Node.js and npm
- MongoDB or MongoDB Atlas account
- Git

### 1. Clone the Repository

```bash
git clone <your-repository-url>
cd tts-application
```

### 2. Set Up the Frontend

Navigate to the frontend directory:

```bash
cd frontend
```

Install dependencies:

```bash
npm install
```

Start the development server:

```bash
npm run dev
```

The frontend will generally be available at:

```text
http://localhost:5173
```

### 3. Set Up the Backend

Open another terminal and navigate to the backend directory:

```bash
cd backend
```

Build the Spring Boot application:

```bash
mvn clean install
```

Start the backend:

```bash
mvn spring-boot:run
```

The backend will generally run at:

```text
http://localhost:8080
```

### 4. Configure MongoDB

Configure your MongoDB connection in the backend environment.

Example configuration:

```properties
spring.data.mongodb.uri=${MONGODB_URI}
spring.data.mongodb.database=${MONGODB_DATABASE}
```

Set the corresponding environment variables before starting the backend.

Never commit database credentials or API keys to GitHub.

## Environment Variables

### Frontend

Create a `.env` file inside the frontend directory:

```env
VITE_API_BASE_URL=http://localhost:8080
```

### Backend

Configure the following environment variables as required:

```env
MONGODB_URI=your_mongodb_connection_string
MONGODB_DATABASE=tts_database
```

Additional provider credentials will be configured when external Text-to-Speech integration is introduced.

## API Overview

The backend exposes REST APIs for communication with the frontend.

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/health` | Check backend availability |
| GET | `/api/voices` | Retrieve available voices |
| POST | `/api/tts` | Generate speech from text |

The availability of each endpoint depends on its implementation and configuration.

## Text-to-Speech Providers

The backend is designed to support integration with external speech-generation services, such as:

- Google Cloud Text-to-Speech
- Microsoft Azure Speech
- Amazon Polly
- ElevenLabs

The final provider will depend on project requirements and integration decisions.

## Future Enhancements

- User authentication and authorization.
- Multiple voice styles and languages.
- Speech-generation history.
- Audio customization, including speed and pitch.
- Text file uploads.
- Improved audio storage and retrieval.
- Favorites and saved voice preferences.
- AI-powered text enhancement.

## Development and Testing

- **Postman:** Test REST API endpoints and responses.
- **Maven:** Build and manage backend dependencies.
- **npm:** Manage frontend dependencies.
- **Git:** Track source code changes.
- **MongoDB:** Store application data and speech-generation metadata.

## Security Considerations

- Store API credentials using environment variables.
- Never expose external provider API keys in frontend code.
- Validate incoming user requests.
- Configure CORS appropriately.
- Handle errors without exposing sensitive internal information.
- Protect audio files and database access.
- Use HTTPS in production.

## Author

**Harshul Purohit**

B.Tech – Computer Science and Engineering (AI & Data Science)

- GitHub: [Harshul-Purohit](https://github.com/Harshul-Purohit)
- LinkedIn: [Connect on LinkedIn](https://www.linkedin.com/in/harshul-purohit-76b92a2b6/)

---

*Built as a Full-Stack Development internship project using React.js, Java Spring Boot and MongoDB.*
