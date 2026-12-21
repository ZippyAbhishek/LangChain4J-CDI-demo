package org.abhi.langchain4jcdidemo.assistant;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AssistantImplTest {

    @Test
    void answerClear_returnsPrefixedString() {
        Assistant assistant = new AssistantImpl();
        String result = assistant.answerClear("test question");
        assertEquals("Answer: test question", result);
    }

    @Test
    void answerClear_withEmptyQuestion() {
        Assistant assistant = new AssistantImpl();
        String result = assistant.answerClear("");
        assertEquals("Answer: ", result);
    }

    @Test
    void answerClear_withSpecialCharacters() {
        Assistant assistant = new AssistantImpl();
        String result = assistant.answerClear("Hello! How are you?");
        assertEquals("Answer: Hello! How are you?", result);
    }
}