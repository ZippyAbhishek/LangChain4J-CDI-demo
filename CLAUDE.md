# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

---
## Commands

Build, run, and test the project using Maven:

```bash
# Build the project (compile)
./mvnw clean package

# Run all tests
./mvnw test

# Run a single test class
./mvnw test -Dorg.junit.platform.console.selectorg.classname="org.abhi.langchain4jcdidemo.LangChain4JCdiDemoApplicationTests"

# Verify code quality
./mvnw verify
```

**Note about `spring-boot:run`**: The `./mvnw spring-boot:run` command starts the app during the Maven build and exits when the build completes. To run the app as a persistent server:

```bash
# Step 1: Build the JAR
./mvnw clean package

# Step 2: Run the embedded server (will keep running until Ctrl+C)
java -jar target/LangChain4J-CDI-demo-0.0.1-SNAPSHOT.jar
```

Then test with:
```bash
curl -X POST http://localhost:8080/assist/ask \
  -H "Content-Type: application/json" \
  -d '{"question": "your question"}'
```
```

## Code Architecture

This is a **Spring Boot + LangChain4J CDI** application providing an AI-powered assistance endpoint. The codebase implements Microprofile Fault Tolerance and Telemetry for resilient AI services.

### Core Components

| Component | Purpose |
|---|---|
| `LangChain4JCdiDemoApplication` | Main Spring Boot application class |
| `Assistant` | CDI-registered AI service interface (`@RegisterAIService`) with `answerClear(String question)` method. Uses Azure OpenAI chat model, chat memory, and doc RAG retriever. Fault tolerance annotations: `@Timeout`, `@Retry`, `@Fallback`. |
| `AssistantResource` | JAX-RS REST endpoint (`POST /assist/ask`) that accepts `QuestionDto` and returns `AnswerDto` via the `Assistant` service. |
| `QuestionDto` | DTO with a `question` field (JSON serialization via JSON-B). |
| `AnswerDto` | DTO with an `answer` field (JSON serialization via JSON-B). |
| `DocRagIngestor` | CDI bean producing an embedding model (`AllMiniLmL6V2`) and `InMemoryEmbeddingStore` for RAG support. |
| `application.properties` | Configuration for LangChain4J CDI plugins (assistant, chat model, chat memory, doc RAG retriever). |
| `DTO/QuestionDto.java` and `DTO/AnswerDto.java` | Data transfer objects with getters/setters (Lombok-free, explicit serialization). |
| `AssistantImpl.java` (if needed) | Concrete implementation of the `Assistant` CDI interface. |

### Request Flow

1. Client sends `POST /assist/ask` with JSON body `{"question": "..."}`
2. `AssistantResource.ask()` delegates to `assistant.answerClear(question)`
3. The `Assistant` CDI service calls the Azure OpenAI chat model with:
   - System prompt: "You are a concise enterprise assistant."
   - User prompt: "Answer clearly: {{question}}"
   - RAG retrieval via `docRagRetriever` (top 3 results, min score 0.6)
   - **Fault Tolerance**: `@Timeout(5 min)`, `@Retry(maxRetries=2)`, `@Fallback` with `chatFallback()`
4. Response returned as JSON `{"answer": "..."}`

### Microprofile Features

- **Fault Tolerance** (`langchain4j-cdi-fault-tolerance`):
  - `@Timeout` - enforces 5-minute operation timeout
  - `@Retry` - retries failed operations (max 2 retries, aborts on Exception)
  - `@Fallback` - provides default response via `chatFallback()` method when service unavailable

- **Telemetry** (`langchain4j-cdi-telemetry`):
  - `SpanChatModelListener` - represents a span for every ChatModelRequest/Response
  - `MetricsChatModelListener` - represents generative AI metrics for every ChatModelRequest

### Configuration

Key settings in `src/main/resources/application.properties`:

- `dev.langchain4j.plugin.assistant.class` — Fully qualified AI service interface class
- `dev.langchain4j.plugin.assistant.scope` — CDI scope (ApplicationScoped)
- Chat model: Azure OpenAI endpoint, deployment, API key, temperature, etc.
- Chat memory: Window memory with max 10 messages, ApplicationScoped
- Doc RAG retriever: EmbeddingStoreContentRetriever with 3 max results, min score 0.6

To add new AI services, update the `@RegisterAIService` annotation on the interface and add corresponding plugin config entries.

### Notes

- The project uses **Jakarta EE 4.1.0** CDI API (not javax).
- Azure OpenAI credentials are expected as environment variables or system properties (`azure.openai.api.key`, `azure.openai.endpoint`, `azure.openai.deployment.name`).
- The `DocRagIngestor` uses a lightweight in-memory embedding store and All-MiniLM-L6-v2 model — suitable for demo/prototyping. For production, replace with a persistent embedding store and stronger model.
- The `QuestionDto` and `AnswerDto` use explicit getters/setters (no Lombok) for JSON-B serialization.
- Tests currently consist of a single `contextLoads()` test. Add more tests under `src/test/java/org/abhi/langchain4jcdidemo/`.
- The `spring-boot:run` Maven goal exits after the build completes. Use `java -jar target.jar` for a persistent server.
- The project currently compiles and tests pass: `./mvnw test` → 1 test, 0 failures, 0 errors.