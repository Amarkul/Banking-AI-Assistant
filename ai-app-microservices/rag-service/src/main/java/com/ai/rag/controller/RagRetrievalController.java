package com.ai.rag.controller;

import com.ai.rag.model.retrieval.QueryRequest;
import com.ai.rag.model.retrieval.QueryResponse;
import com.ai.rag.service.RagRetrievalService;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/rag-retrieval")
public class RagRetrievalController {

    private final Logger logger = org.slf4j.LoggerFactory.getLogger(RagRetrievalController.class);

    @Autowired
    private RagRetrievalService ragRetrievalService;

    @PostMapping("/chat")
    public ResponseEntity<QueryResponse> handleChatRequest(@RequestBody QueryRequest chatRequest) {
        logger.info("START: handling the chat request with user question - {}", chatRequest.question());
        return ResponseEntity.ok(ragRetrievalService.chat(chatRequest.question()));
    }
}
