package com.banking.transaction.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @GetMapping("/reports")
    public ResponseEntity<String> reports() {
        return ResponseEntity.ok("Admin-only transaction reports");
    }
}
