package com.ai.rag.service;

import com.ai.rag.model.DocumentMetaData;
import com.ai.rag.model.IngestionRequest;
import com.ai.rag.model.IngestionResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.document.Document;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.pgvector.PgVectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class RagIngestionService {

    private final Logger logger = LoggerFactory.getLogger(RagIngestionService.class);

    @Autowired
    private PgVectorStore vectorStore;

    /**
     *  End to End Ingestion: read -> chunk -> embed -> store
    */
    public IngestionResponse ingestDocument(IngestionRequest request) {
        // Implement your ingestion logic here

        String documentId = UUID.randomUUID().toString();
        String ingestedAt = Instant.now().toString();

        try {

            Document document = new Document(request.content(), Map.of("source",request.documentName()));

            @SuppressWarnings("deprecation")
            TokenTextSplitter splitter = new TokenTextSplitter();
            List<Document> chunks = splitter.split(List.of(document));

            logger.info("No. of document pages " + chunks.size());

            List<Document> finalDocument = chunks.stream()
                    .map(chunk -> new Document(chunk.getText(), Map.of(
                            "documentId", documentId,
                            "documentName", request.documentName(),
                            "source", chunk.getMetadata().get("source"),
                            "ingestedAt", ingestedAt)))
                    .toList();

            vectorStore.add(finalDocument);

            logger.info("Ingested {} chunks for document {}", finalDocument.size(), request.documentName());

            return new IngestionResponse(
                    documentId,
                    "SUCCESS",
                    finalDocument.size(),
                    "Ingested " + finalDocument.size() + " chunks for document " + request.documentName());

        } catch (Exception e) {
            logger.error("Error during ingestion: {}", e.getMessage());
            return new IngestionResponse(
                    documentId,
                    "FAILED",
                    0,
                    e.getMessage());
        }
    }


}
