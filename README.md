# LangChain4j + Spring Boot + Groq (basic)

A minimal Spring Boot app that chats with an LLM on Groq, with a Swagger UI and a simple web chat page.

## Run
Get an API key at https://console.groq.com/keys, then:
```bash
export GROQ_API_KEY=gsk_...
mvn spring-boot:run
```
(PowerShell: `$env:GROQ_API_KEY="gsk_..."`)

## URLs
| URL                                    | What                         |
|----------------------------------------|------------------------------|
| http://localhost:8080/                 | Web chat UI                  |
| http://localhost:8080/swagger-ui.html  | Swagger UI (try the API)     |
| http://localhost:8080/v3/api-docs      | OpenAPI JSON                 |

## Swagger / OpenAPI
The project uses `springdoc-openapi-starter-webmvc-ui` to generate an OpenAPI
specification from the Spring MVC controller endpoints. Once the application is
running, open [Swagger UI](http://localhost:8080/swagger-ui.html) to explore and
try the API interactively. The generated OpenAPI document is available at
[http://localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs).

## API
```bash
# JSON (used by the UI)
curl -X POST http://localhost:8080/api/chat \
  -H "Content-Type: application/json" \
  -d '{"message":"What is Spring Boot?"}'

# Quick GET
curl "http://localhost:8080/api/chat?message=Hello"
```

## How it works
- Groq's API is OpenAI-compatible, so `langchain4j-open-ai-spring-boot-starter` is reused with `base-url` set to `https://api.groq.com/openai/v1`.
- The starter registers a `ChatModel` bean from `application.properties`; `ChatController` injects it.
- `springdoc-openapi-starter-webmvc-ui` generates the OpenAPI spec and Swagger UI automatically from the controller.
- `src/main/resources/static/index.html` is a single-file chat page served by Spring Boot and calls `POST /api/chat`.

## Project layout
```
src/main
├── java/com/example/demo/
│   ├── DemoApplication.java
│   ├── ChatController.java
│   ├── ChatRequest.java
│   └── ChatResponse.java
└── resources/
    ├── application.properties
    └── static/index.html
```

## Notes
- The model name is set in `application.properties`; Groq's available models change, see https://console.groq.com/docs/models.
- This UI has no conversation memory: each message is sent independently. Memory needs an AI Service with `ChatMemory`.
- There's no authentication, so don't expose it publicly with your API key attached.

Requires Java 25+ (the latest LTS release).
