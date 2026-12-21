package org.abhi.langchain4jcdidemo.assistant;

import org.abhi.langchain4jcdidemo.DTO.QuestionDto;
import org.abhi.langchain4jcdidemo.DTO.AnswerDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/assist")
public class AssistantResource {

    @Autowired
    Assistant assistant;

    @PostMapping("/ask")
    public AnswerDto ask(QuestionDto q) {
        return new AnswerDto(assistant.answerClear(q.getQuestion()));
    }
}