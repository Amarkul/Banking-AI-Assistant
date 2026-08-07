package com.banking.transaction.controller;

import com.banking.transaction.model.Transactions;
import com.banking.transaction.service.AIAnalysisService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/transactions")
public class AITransactionController {

    private final Logger logger = LoggerFactory.getLogger(AITransactionController.class);
    @Autowired
    private AIAnalysisService aiAnalysisService;

    //1st - AI Service
    @PostMapping("/ai/analyze")
    public ResponseEntity<String> analyzeTransaction(@RequestBody Transactions transactions) {
        logger.info("Received transaction data for analysis: {}", transactions);

        String result = aiAnalysisService.analyzeTransaction(transactions);
        return ResponseEntity.ok(result);
    }

}
