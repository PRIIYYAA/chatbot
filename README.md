# WhatsApp Chatbot Simulation

## Description
This project is a simple WhatsApp chatbot backend built using Spring Boot.

## Features
- REST API endpoint (/webhook)
- Accepts JSON input
- Responds to messages:
  - Hi → Hello
  - Bye → Goodbye
- Logs incoming messages

## API Example

POST /webhook

Request:
{
  "message": "Hi"
}

Response:
Hello

## How to Run
1. Open project in VS Code
2. Run ChatbotApplication.java
3. Use Postman to test API

## Tech Used
- Java
- Spring Boot
