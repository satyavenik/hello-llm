# Hello LLM Project Setup Guide

## Prerequisites Installation

### 1. Install Java Development Kit (JDK)

1. Download JDK from [Oracle's official website](https://www.oracle.com/java/technologies/downloads/) or use OpenJDK
2. Run the installer and follow the installation wizard
3. Verify installation by opening Command Prompt and typing:
   ```
   java -version
   ```

### 2. Set Up Java Environment Variables

1. Open System Properties (Right-click on 'This PC' > Properties > Advanced System Settings)
2. Click "Environment Variables"
3. Under "System Variables", click "New"
   - Variable name: `JAVA_HOME`
   - Variable value: Path to your JDK installation (e.g., `C:\Program Files\Java\jdk-17`)
4. Edit "Path" variable and add:
   - `%JAVA_HOME%\bin`
5. Click "OK" to save changes
6. Verify by opening a new Command Prompt and typing:
   ```
   echo %JAVA_HOME%
   ```

### 3. Install an IDE

#### Option 1: IntelliJ IDEA (Recommended)
1. Download IntelliJ IDEA from [JetBrains website](https://www.jetbrains.com/idea/download/)
2. Choose Community Edition (free) or Ultimate Edition
3. Run the installer and follow the installation wizard
4. During first launch, select your preferred plugins and theme

#### Option 2: Eclipse
1. Download Eclipse IDE for Enterprise Java Developers from [Eclipse website](https://www.eclipse.org/downloads/)
2. Run the installer
3. Select "Eclipse IDE for Enterprise Java Developers" during installation
4. Choose your workspace location when prompted

## Project Setup

### 1. Clone the Repository
```
git clone [repository-url]
cd hello-llm
```

### 2. Configure OpenAI API Key

1. Create an account on [OpenAI Platform](https://platform.openai.com/)
2. Generate an API key from your OpenAI dashboard
3. Open `src/main/resources/application.properties`
4. Add your configuration:
   ```properties
   # OpenAI Configuration
   spring.ai.openai.api-key=your-api-key-here
   spring.ai.openai.base-url=https://api.openai.com
   spring.ai.openai.model=gpt-3.5-turbo
   
   # Optional Configuration
   spring.ai.openai.timeout=60s
   spring.ai.openai.max-tokens=2048
   ```
   
**Important**: Never commit your API key to version control. Consider using environment variables or a secure configuration management system in production.

### 3. Build and Run the Project

1. Using Maven from command line:
   ```
   mvn clean install
   mvn spring-boot:run
   ```

2. Or using IDE:
   - Open the project in your IDE
   - Right-click on `DemoApplication.java`
   - Select "Run DemoApplication"

### 4. Verify Installation

1. The application will start on port 8080 by default
2. Access the Swagger UI documentation at:
   ```
   http://localhost:8080/swagger-ui.html
   ```
3. Test the chat endpoint using the Swagger UI or with a POST request to:
   ```
   http://localhost:8080/api/v1/chat/generate
   ```

## Testing with Postman

### Setup Postman

1. Download and install [Postman](https://www.postman.com/downloads/)
2. Import the provided collection:
   - Open Postman
   - Click "Import" button
   - Select the `Hello-LLM.postman_collection.json` file from the project root
   
### Sample Requests

#### Generate Chat Response
- Method: POST
- URL: `http://localhost:8080/api/v1/chat/generate`
- Headers:
  ```
  Content-Type: application/json
  ```
- Request Body:
  ```json
  {
    "prompt": "What is the capital of France?",
    "model": "gpt-3.5-turbo"  // optional parameter
  }
  ```

Example without optional model parameter:
  ```json
  {
    "prompt": "What is the capital of France?"
  }
  ```

#### Sample Response
```json
{
    "content": "The capital of France is Paris.",
    "model": "gpt-4-0613"
}
```

### Testing Steps
1. Start the application using the instructions in the "Build and Run the Project" section
2. Open Postman and select the imported "Hello-LLM" collection
3. Open the "Generate Chat Response" request
4. Click "Send" to test the endpoint
5. You should receive a response with the AI-generated content

The collection includes example requests that you can modify according to your needs. Make sure the application is running locally before testing the endpoints.

## Troubleshooting

### Common Issues and Solutions

1. **Java Not Found**
   - Verify JAVA_HOME environment variable is set correctly
   - Ensure Java is in your system PATH
   - Try opening a new command prompt after setting environment variables

2. **Build Failures**
   - Ensure Maven is installed and in your PATH
   - Try clearing Maven cache: `mvn clean`
   - Check for Java version compatibility

3. **API Key Issues**
   - Verify the API key is correctly set in application.properties (no quotes around the key)
   - Check for any leading or trailing whitespace in the API key
   - Ensure you're using the correct property name: `spring.ai.openai.api-key` (with hyphen)

4. **400 Bad Request Error**
   - Verify you're using a valid OpenAI model (e.g., gpt-3.5-turbo, gpt-4)
   - Check if your API key has the necessary permissions
   - Ensure your request doesn't exceed token limits
   - Check application logs for detailed error messages

5. **Connection Issues**
   - Verify your internet connection
   - Check if you need to configure a proxy
   - Ensure the base URL is correct: `https://api.openai.com`

### Debugging Tips

1. Enable Debug Logging
   Add to application.properties:
   ```properties
   logging.level.com.example.demo=DEBUG
   ```

2. Check Response Headers
   - Use tools like Postman to inspect response headers
   - Look for specific error messages in the response body

3. Validate Configuration
   - Double-check all property names in application.properties
   - Ensure no typos in the API key
   - Verify the model name is correct

For additional support, please create an issue in the repository.

