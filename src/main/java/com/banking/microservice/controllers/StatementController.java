package com.banking.microservice.controllers;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.banking.microservice.entity.Transaction;
import com.banking.microservice.service.DocumentService;
import com.banking.microservice.service.StatementService;

@RestController
@RequestMapping("/statement")
class StatementController {
    @Autowired public StatementService s;
    @Autowired public DocumentService d;

    @GetMapping("/history")
    public List<Transaction> history(Long accountId) {
        return s.history(accountId);
    }

    @GetMapping("/range")
    public List<Transaction> range(Long accountId, LocalDate start, LocalDate end) {
        return s.byDate(accountId, start, end);
    }

    @GetMapping("/export")
    public ResponseEntity<byte[]> export(Long accountId, String type) {
        List<Transaction> txns = s.history(accountId);
        byte[] file = "PDF".equalsIgnoreCase(type) ? d.pdf(txns) : d.excel(txns);
        return ResponseEntity.ok().body(file);
    }
}
