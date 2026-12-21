package org.abhi.langchain4jcdidemo.assistant;

import dev.langchain4j.cdi.spi.RegisterAIService;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import jakarta.enterprise.context.ApplicationScoped;

@RegisterAIService(
        scope = ApplicationScoped.class,
        chatModelName = "default",
        chatMemoryName = "chat-memory",
        contentRetrieverName="docRagRetriever")
public interface Assistant {

    @SystemMessage("You are a concise enterprise assistant.")
    @UserMessage("Answer clearly: {{question}}")
    String answerClear(String question);
}
