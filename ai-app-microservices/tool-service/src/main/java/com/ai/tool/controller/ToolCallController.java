package com.ai.tool.controller;

import com.ai.tool.model.RequestDto;
import com.ai.tool.service.ToolCallService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tool-call")
public class ToolCallController {

    private final Logger log = LoggerFactory.getLogger(ToolCallController.class);

    @Autowired
    private ToolCallService toolCallService;

    @PostMapping("/call")
    public ResponseEntity<String> callTool(@RequestBody RequestDto requestDto) {
        log.info("Received request to call tool");
        String result = toolCallService.callLlmWithTool(requestDto.userQuery());
        return ResponseEntity.ok(result);
    }
}
