# Agent-one-file

A simple Spring Boot AI agent powered by **Spring AI** and the **Google Gemini API**. Send a prompt to `/agent`, and the agent calls a Java `@Tool` (`createFile`) to create text files inside the `agent-files` folder.

## Tech Stack
- Java 17+ (Maven)
- Spring Boot 4.2.1 (`spring-boot-starter-webmvc`)
- Spring AI 2.1.1 (`spring-ai-starter-model-google-genai`)
- Gemini API (`gemini-3.5-flash-lite`)

## Setup
1. Get a key from Google AI Studio and set it as an environment variable:
   - **Windows (PowerShell):** `$env:GEMINI_API_KEY="your-api-key-here"`
   - **Linux / macOS:** `export GEMINI_API_KEY="your-api-key-here"`
   - **IntelliJ:** Run → Edit Configurations → Environment variables
2. Configure `src/main/resources/application.properties`:
   ```properties
   spring.ai.google.genai.api-key=${GEMINI_API_KEY}
   spring.ai.google.genai.chat.model=gemini-3.5-flash-lite
   ```

## Run
Run `AgentOneFileApplication` in IntelliJ, or start from the terminal:
```powershell
.\mvnw.cmd spring-boot:run
```
*(Linux / macOS: `./mvnw spring-boot:run`)*

## Test
**PowerShell:**
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/agent" -Method Get -Body @{ prompt = "Create a file called hello.txt with the text Hello from my Java agent" }
```

**Browser / Postman (`GET`):**
```text
http://localhost:8080/agent?prompt=Create%20a%20file%20called%20hello.txt%20with%20the%20text%20Hello%20from%20my%20Java%20agent
```

The folder `./agent-files/` is created automatically on first run, and path traversal outside that folder is blocked.
