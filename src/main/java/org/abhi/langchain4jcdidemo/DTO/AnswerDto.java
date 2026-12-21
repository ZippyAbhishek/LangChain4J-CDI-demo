package org.abhi.langchain4jcdidemo.DTO;

import java.io.Serializable;

public class AnswerDto implements Serializable {
    private String answer;

    public AnswerDto() {}

    public AnswerDto(String answer) {
        this.answer = answer;
    }
}