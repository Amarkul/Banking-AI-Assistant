package com.ai.mcp.client.controller;

import com.ai.mcp.client.model.RequestDto;
import com.ai.mcp.client.service.McpClientChatService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mcp-client")
public class McpClientChatController {

    private final Logger log = LoggerFactory.getLogger(McpClientChatController.class);

    @Autowired
    private McpClientChatService mcpClientChatService;

    @PostMapping("/chat")
    public ResponseEntity<String> chat(@RequestBody RequestDto requestDto) {
        log.info("Received chat message: {}", requestDto.userQuery());
        return ResponseEntity.ok(mcpClientChatService.processMessage(requestDto));
    }

}
