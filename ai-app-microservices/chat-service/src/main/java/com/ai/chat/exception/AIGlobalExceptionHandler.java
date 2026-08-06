package com.ai.chat.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class AIGlobalExceptionHandler {

        private static final Logger logger = LoggerFactory.getLogger(AIGlobalExceptionHandler.class);

        @ExceptionHandler(IllegalArgumentException.class)
        public ResponseEntity<ErrorResponse> handleIllegalArgumentException(IllegalArgumentException ex, WebRequest request) {
                logger.error("IllegalArgumentException: {}", ex.getMessage(), ex);
                ErrorResponse errorResponse = new ErrorResponse(
                            HttpStatus.BAD_REQUEST.value(),
                            "Invalid input: " + ex.getMessage(),
                            request.getDescription(false),
                            java.time.LocalDateTime.now()
                        );
                return ResponseEntity.badRequest().body(errorResponse);
        }

        @ExceptionHandler(Exception.class)
        public ResponseEntity<ErrorResponse> handleGenericException(Exception ex, WebRequest request) {
                logger.error("Exception: {}", ex.getMessage(), ex);
                ErrorResponse errorResponse = new ErrorResponse(
                            HttpStatus.INTERNAL_SERVER_ERROR.value(),
                            "An unexpected error occurred: " + ex.getMessage(),
                            request.getDescription(false),
                            java.time.LocalDateTime.now()
                        );
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
}
