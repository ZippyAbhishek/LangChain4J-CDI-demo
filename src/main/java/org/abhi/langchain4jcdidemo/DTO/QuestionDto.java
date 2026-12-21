package org.abhi.langchain4jcdidemo.DTO;

import java.io.Serializable;

public class QuestionDto implements Serializable {
    private String question;

    public QuestionDto() {}

    public QuestionDto(String question) {
        this.question = question;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }
}