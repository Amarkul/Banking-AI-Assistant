package com.banking.transaction.service;

import com.banking.transaction.client.AIClient;
import com.banking.transaction.model.AIAnalysisResult;
import com.banking.transaction.model.Transaction;
import com.banking.transaction.model.Transactions;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AIAnalysisService {

    private final AIClient aiClient;

    public AIAnalysisService(AIClient aiClient) {
        this.aiClient = aiClient;
    }

    public String analyzeTransaction(Transactions transaction) {
        return aiClient.getTransactionAnalysis(transaction);
    }

}
