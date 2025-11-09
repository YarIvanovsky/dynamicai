# Dynamic AI Service

A Spring Boot application that provides a flexible AI service supporting multiple AI providers. This service allows users to register with their preferred AI provider and API key, then make AI generation requests through a unified interface.

## Prerequisites

- Java 21
- Spring Boot 3.5.7
- SpringAI 1.0.3

## Project Structure

```
com.example.dynamicai/
├── DynamicaiApplication.java     # Main application class
├── config/
│   └── AiConfig.java            # AI configuration
├── controller/
│   └── AIController.java        # REST API endpoints
├── model/
│   ├── User.java                # User model
│   └── UserRequest.java         # Request model for AI generation
└── service/
    └── AIService.java          # Business logic implementation
```

## API Endpoints

### Register a New User

```http
POST /ai/register?userId={userId}&provider={provider}&apiKey={apiKey}
```

**Parameters:**
- `userId`: Unique identifier for the user
- `provider`: AI provider (currently supports 'openai' or 'anthropic')
- `apiKey`: Your API key for the specified provider

### Update API Key

```http
POST /ai/update-key?userId={userId}&newApiKey={newApiKey}
```

**Parameters:**
- `userId`: Existing user ID
- `newApiKey`: New API key to update

### Generate Text

```http
POST /ai/generate
Content-Type: application/json

{
    "userId": "user123",
    "prompt": "Tell me a joke about programming"
}
```

**Request Body:**
- `userId`: Registered user ID
- `prompt`: The prompt to send to the AI model


