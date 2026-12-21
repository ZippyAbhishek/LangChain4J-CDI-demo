package org.abhi.langchain4jcdidemo.DTO;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuestionDtoTest {

    @Test
    void questionDto_canBeCreatedWithQuestion() {
        QuestionDto dto = new QuestionDto("What is cloud computing?");
        assertEquals("What is cloud computing?", dto.getQuestion());
    }

    @Test
    void questionDto_defaultConstructorSetsNull() {
        QuestionDto dto = new QuestionDto();
        assertNull(dto.getQuestion());
    }

    @Test
    void questionDto_setterWorks() {
        QuestionDto dto = new QuestionDto();
        dto.setQuestion("Test question");
        assertEquals("Test question", dto.getQuestion());
    }
}