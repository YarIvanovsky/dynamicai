# Dynamic AI Client

A Spring Boot 3.4.11 application built with Java 21 that provides a unified interface for interacting with multiple AI providers (OpenAI, Anthropic) with dynamic API key management. This is a demo skeleton project showcasing clean architecture and modern Java practices.

## Project Structure

```
src/main/java/com/example/dynamicai/
├── config/           # Configuration classes
│   └── AppProperties.java
├── controller/       # REST controllers
│   └── AIClientController.java
├── model/            # Data models
│   ├── User.java     # User record with id, provider, and apiKey
│   └── UserRequest.java  # Request DTO for text generation
└── service/          # Business logic
    ├── AIClient.java         # Interface for AI clients
    ├── AIClientFactory.java  # Factory for creating AI client instances
    ├── AIService.java        # Main service layer
    ├── AnthropicClient.java  # Anthropic API implementation
    ├── MockAIClient.java     # Mock implementation for testing
    └── OpenAIClient.java     # OpenAI API implementation
```

### Configuration

Edit `src/main/resources/application.properties`:

```properties
# Server port
server.port=8080

# Enable/disable mock mode (true/false)
app.mock-enabled=true

# Test user configuration (used in mock mode)
app.test-user.id=testuser
app.test-user.provider=openai
app.test-user.api-key=testkey123
```

The application will be available at `http://localhost:8080`

## API Endpoints

### 1. Register User
```http
POST http://localhost:8080/ai/register
```
**Params (x-www-form-urlencoded):**

| Key      | Value          | Description | Required |
|----------|----------------|-------------|----------|
| userId   | `testuser`     | Unique user ID | Yes |
| provider | `openai`       | AI provider (openai/anthropic) | Yes |
| apiKey   | `your-api-key` | Provider API key | Yes |

---

### 2. Update API Key
```http
POST http://localhost:8080/ai/update-key
```
**Params (x-www-form-urlencoded):**

| Key      | Value         | Description | Required |
|----------|---------------|-------------|----------|
| userId   | `testuser`    | Existing user ID | Yes |
| newApiKey| `new-key-here`| New API key | Yes |

---

### 3. Generate Text
```http
POST http://localhost:8080/ai/generate
Content-Type: application/json
```
**Request Body (raw JSON):**
```json
{
    "userId": "testuser",
    "prompt": "Hello, how are you?"
}
```

