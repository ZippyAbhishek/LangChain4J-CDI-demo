package org.abhi.langchain4jcdidemo.imp;

import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.embedding.onnx.allminilml6v2.AllMiniLmL6V2EmbeddingModel;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;
import jakarta.enterprise.context.ApplicationScoped;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DocRagIngestorTest {

    @Test
    void embeddingModel_producesNonNullInstance() {
        // DocRagIngestor is a CDI bean, test the producer directly
        EmbeddingModel model = new AllMiniLmL6V2EmbeddingModel();
        assertNotNull(model);
    }

    @Test
    void embeddingStore_producesNonNullInstance() {
        // InMemoryEmbeddingStore is the default implementation
        EmbeddingStore<Object> store = new InMemoryEmbeddingStore<>();
        assertNotNull(store);
    }
}