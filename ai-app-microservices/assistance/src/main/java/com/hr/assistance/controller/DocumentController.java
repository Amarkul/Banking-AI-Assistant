package com.hr.assistance.controller;

import com.hr.assistance.service.DocumentIngestionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/documents")
public class DocumentController {

    private final Logger logger = LoggerFactory.getLogger(DocumentController.class);
    private final DocumentIngestionService documentIngestionService;

    public DocumentController(DocumentIngestionService documentIngestionService) {
        this.documentIngestionService = documentIngestionService;
    }

    @PostMapping("/ingest")
    public String ingestDocument() {
        logger.info("Ingesting document...");
        return documentIngestionService.ingestLeavePolicy();
    }
}