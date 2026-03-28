# AI-HR-CHAT-BOT

## Overview

**AI-HR-CHAT-BOT** This project is implemented as a Java SpringBoot application and is designed to be extended with HR-specific logic.

It supports the below use cases : 

- Candidate Q&A (roles, hiring process, policies)
- Candidate screening and pre-interview interactions
- Internal HR assistance (FAQs, basic workflows)

## Technologies Used
- Java SpringBoot
- OpenAI API (for chatbot functionality)
- RESTful API design
- Maven (for project management)
- JUnit (for testing)
- Docker (for containerization)
- Git (for version control)
- Postman (for API testing)

## Setup Instructions
1. Clone the repository:
   ```bash
   git clone
    ```
2. Navigate to the project directory:
3. ```bash
   cd ai-hr-chat-bot
   ```
4. Build the project using Maven:
5. ```bash
   mvn clean install
   ```
6. Run the application:
    ```bash
      mvn spring-boot:run
      ```                   
7. The application will start on `http://localhost:8080`.
8. Use Postman or any API client to test the endpoints.

## API Endpoints
- `POST /api/chat` – Send a message to the HR chatbot and receive a response
- `POST /api/screen` – Candidate screening interaction
- `GET /health` – Application health check

## Docker & Local Infrastructure
To run the application using Docker, follow these steps:
1. Build the Docker image:
2. ```bash
   docker build -t ai-hr-chat-bot .
   ```
3. Run the Docker container:
4. ```bash
   docker run -p 8080:8080 ai-hr-chat-bot
   ```


