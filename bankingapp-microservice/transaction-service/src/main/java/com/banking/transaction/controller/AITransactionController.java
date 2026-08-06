package com.banking.transaction.controller;

import com.banking.transaction.model.Transactions;
import com.banking.transaction.service.AIAnalysisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/transactions")
public class AITransactionController {

    @Autowired
    private AIAnalysisService aiAnalysisService;

    //1st - AI Service
    @PostMapping("/ai/analyze")
    public ResponseEntity<String> analyzeTransaction(@RequestBody Transactions transactions) {
        String result = aiAnalysisService.analyzeTransaction(transactions);
        return ResponseEntity.ok(result);
    }

}
