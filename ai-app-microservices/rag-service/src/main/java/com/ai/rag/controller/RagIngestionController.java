package com.ai.rag.controller;


import com.ai.rag.model.DocumentMetaData;
import com.ai.rag.model.IngestionRequest;
import com.ai.rag.model.IngestionResponse;
import com.ai.rag.service.RagIngestionService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rag-ingestion")
public class RagIngestionController {

    private final Logger logger = LoggerFactory.getLogger(RagIngestionController.class);

    @Autowired
    RagIngestionService ragIngestionService;

    @PostMapping(value = "/ingest", consumes = "application/json", produces = "application/json")
    public ResponseEntity<IngestionResponse> ingestData(@Valid @RequestBody IngestionRequest ingestionRequest) {
        logger.info("START: Ingesting document with name: {}", ingestionRequest.documentName());

        return ResponseEntity.ok(ragIngestionService.ingestDocument(ingestionRequest));
    }

}
