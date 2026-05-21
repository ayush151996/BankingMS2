package com.banking.microservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronization;

import com.banking.microservice.entity.Loan;
import com.banking.microservice.entity.User;
import com.banking.microservice.repo.LoanRepo;
import com.banking.microservice.repo.UserRepo;
@Service
public class LoanService {

    @Autowired LoanRepo repo;
    @Autowired EmailService emailService;
    @Autowired UserRepo userRepo;

    @Transactional
    public Loan apply(Loan l) {

        if (l.getRequestedBy() == null || l.getRequestedBy().getId() == null) {
            throw new RuntimeException("User ID is required");
        }
        Long userId = l.getRequestedBy().getId();

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        l.setRequestedBy(user);
        l.setStatus("SUBMITTED");
        Loan saved = repo.save(l);
        TransactionSynchronizationManager.registerSynchronization(
            new TransactionSynchronization() {
                @Override
                public void afterCommit() {
                    emailService.send(
                        user.getEmail(),
                        "Loan Application Submitted",
                        "Your Loan Application ID: " + saved.getId() +
                        " for Amount: " + saved.getAmount()
                    );
                }
            }
        );

        return saved;
    }
}