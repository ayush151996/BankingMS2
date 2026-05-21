package com.banking.microservice.service;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.banking.microservice.entity.Transaction;
import com.banking.microservice.repo.TxnRepo;

@Service
public class StatementService {
    @Autowired TxnRepo repo;

    public List<Transaction> history(Long accountId) {
        return repo.findAll().stream()
                .filter(t -> accountId.equals(t.sender) || accountId.equals(t.receiver))
                .sorted(Comparator.comparing(t -> t.date))
                .toList();
    }

    public List<Transaction> byDate(Long accountId, LocalDate s, LocalDate e) {
        return history(accountId).stream()
                .filter(t -> !t.date.toLocalDate().isBefore(s) && !t.date.toLocalDate().isAfter(e))
                .toList();
    }
}