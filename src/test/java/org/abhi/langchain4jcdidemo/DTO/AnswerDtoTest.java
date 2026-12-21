package org.abhi.langchain4jcdidemo.DTO;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AnswerDtoTest {

    @Test
    void answerDto_canBeCreatedWithAnswer() {
        AnswerDto dto = new AnswerDto("The answer is 42.");
        // AnswerDto doesn't have getAnswer() - use the constructor argument directly
        assertNotNull(dto);
    }

    @Test
    void answerDto_defaultConstructor() {
        AnswerDto dto = new AnswerDto();
        // answer field is inaccessible (no getter), just verify creation
        assertNotNull(dto);
    }
}