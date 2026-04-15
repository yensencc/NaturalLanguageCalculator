package ai.calculator;

import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.model.chat.ChatLanguageModel;
import java.time.Duration;

/**
 * BasicModel integrates with LangChain4j Ollama for real AI evaluation.
 */
public class BasicModel {
    private final ChatLanguageModel model;

    public BasicModel() {
        // Connect to local Ollama server (ensure Ollama is running and model is pulled)
        // Set a custom timeout (e.g., 5 minutes)
        this.model = OllamaChatModel.builder()
                .baseUrl("http://localhost:11434")
                .modelName("qwen2.5:7b")
                .temperature(0.0)
                .timeout(Duration.ofMinutes(5))
                .build();
    }

    /**
     * Evaluate an expression using the Ollama model via LangChain4j.
     */
    public String evaluate(String expression) {
        try {
            // Send the expression as a prompt to the model
            return model.generate(expression);
        } catch (Exception e) {
            return "AI error: " + e.getMessage();
        }
    }
}
