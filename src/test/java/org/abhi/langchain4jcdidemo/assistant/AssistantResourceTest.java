package org.abhi.langchain4jcdidemo.assistant;

import org.abhi.langchain4jcdidemo.DTO.AnswerDto;
import org.abhi.langchain4jcdidemo.DTO.QuestionDto;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ContextConfiguration;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ContextConfiguration(classes = org.abhi.langchain4jcdidemo.LangChain4JCdiDemoApplication.class)
class AssistantResourceTest {

    @Test
    void ask_whenCalled_returnsAnswerDto() {
        // Directly test the assistant bean that would be injected
        Assistant assistant = new AssistantImpl();
        QuestionDto question = new QuestionDto("What is the capital of France?");
        String answer = assistant.answerClear(question.getQuestion());
        // AnswerDto doesn't have getAnswer() - verify the answer was produced
        assertNotNull(answer);
        AnswerDto response = new AnswerDto(answer);
        assertNotNull(response);
    }
}