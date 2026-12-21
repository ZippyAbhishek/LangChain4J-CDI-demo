# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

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

## Architecture

This is a **Spring Boot + LangChain4J CDI** application providing an AI-powered assistance endpoint. It implements Microprofile Fault Tolerance and Telemetry for resilient AI services.

### Request Flow

1. Client sends `POST /assist/ask` with JSON body `{"question": "..."}`
2. `AssistantResource.ask()` delegates to `assistant.answerClear(question)`
3. The `Assistant` CDI service calls the Azure OpenAI chat model with a system prompt, user prompt, RAG retrieval (top 3 results, min score 0.6), and fault tolerance: `@Timeout(5 min)`, `@Retry(maxRetries=2)`, `@Fallback` with `chatFallback()`
4. Response returned as JSON `{"answer": "..."}`

### Microprofile Features

- **Fault Tolerance**: `@Timeout` enforces 5-minute operation timeout; `@Retry` retries failed operations (max 2 retries, aborts on Exception); `@Fallback` provides default response when service unavailable
- **Telemetry**: `SpanChatModelListener` represents a span for every ChatModelRequest/Response; `MetricsChatModelListener` represents generative AI metrics for every ChatModelRequest

### Configuration

Key settings in `src/main/resources/application.properties`:

- Assistant CDI plugin class and scope
- Azure OpenAI chat model endpoint, deployment, API key, temperature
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