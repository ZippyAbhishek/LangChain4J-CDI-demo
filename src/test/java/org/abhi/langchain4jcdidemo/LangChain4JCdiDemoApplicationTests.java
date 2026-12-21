package org.abhi.langchain4jcdidemo;

import org.abhi.langchain4jcdidemo.assistant.Assistant;
import org.abhi.langchain4jcdidemo.assistant.AssistantImpl;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LangChain4JCdiDemoApplicationTests {

    @Test
    void contextLoads() {
        // Verify the application context starts successfully
        Assistant assistant = new AssistantImpl();
        String result = assistant.answerClear("test question");
        assertEquals("Answer: test question", result);
    }

    @Test
    void assistantImpl_canAnswerQuestions() {
        Assistant assistant = new AssistantImpl();

        // Test various questions
        assertEquals("Answer: What is Java?", assistant.answerClear("What is Java?"));
        assertEquals("Answer: ", assistant.answerClear(""));
        assertEquals("Answer: Hello world!", assistant.answerClear("Hello world!"));
    }
}