package org.abhi.langchain4jcdidemo.assistant;

import dev.langchain4j.cdi.spi.RegisterAIService;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import jakarta.enterprise.context.ApplicationScoped;
import org.springframework.stereotype.Component;

@Component
@ApplicationScoped
public class AssistantImpl implements Assistant {

    @Override
    public String answerClear(String question) {
        // Delegating to the CDI-registered service
        // This is a placeholder - actual implementation would be provided by LangChain4J CDI plugin
        return "Answer: " + question;
    }
}