package com.ai.rag.service;

import com.ai.rag.constant.SystemPrompts;
import com.ai.rag.model.retrieval.QueryResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RagRetrievalService {

    private final Logger logger = LoggerFactory.getLogger(RagRetrievalService.class);
    private ChatClient chatClient;

    public RagRetrievalService(ChatClient.Builder chatClientBuilder, VectorStore vectorStore) {
        this.chatClient = chatClientBuilder
                .defaultAdvisors(QuestionAnswerAdvisor.builder(vectorStore)
                        .searchRequest(SearchRequest.builder()
                                .topK(3)
                                .similarityThreshold(0.5)
                                .build())
                        .build())
                .build();

    }

    public QueryResponse chat(String question) {

        logger.info("START: inside the RagRetrievalService chat method.");
        String llm_answer = chatClient.prompt()
                .system(SystemPrompts.SYS_PROMPT_1)
                .user(question)
                .call()
                .content();

        return new QueryResponse(llm_answer);

    }
}
