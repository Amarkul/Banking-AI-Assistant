package com.ai.mcp.tools;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

@Service
public class DemoTools {

    private final Logger logger = LoggerFactory.getLogger(DemoTools.class);

    @McpTool(name = "greeting", description = "Returns a greeting message")
    public String greeting(
            @McpToolParam(description = "name of the person to greet", required = true) String name) {

        logger.info("Greeting called with name: {}", name);
        return "Hello, " + name + "Welcome to the MCP Server!";
    }

    @McpTool(name = "calculate_sum", description = "Returns the sum of two numbers")
    public int calculateSum(
            @McpToolParam(description = "first number", required = true) int a,
            @McpToolParam(description = "second number", required = true) int b) {

        logger.info("Calculate sum called with a: {}, b: {}", a, b);
        return a + b;
    }
}
