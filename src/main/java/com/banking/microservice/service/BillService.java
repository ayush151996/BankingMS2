package com.banking.microservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import com.banking.microservice.entity.Account;
import com.banking.microservice.entity.Bill;
import com.banking.microservice.entity.User;
import com.banking.microservice.repo.AccountRepo;
import com.banking.microservice.repo.UserRepo;

@Service
public class BillService {
    @Autowired AccountRepo repo;
    @Autowired EmailService emailService;
    @Autowired UserRepo userRepo;

    @Transactional
    public byte[] pay(Bill b) {
    	
    	User u = repo.findById(b.accountId).orElseThrow().getUser();
    	
    	Long userId = u.getId();

        User user = userRepo.findById(userId)
                  .orElseThrow(() -> new RuntimeException("User not found"));
    	
        Account acc = repo.findById(b.accountId).orElseThrow();
        if (acc.balance < b.amount) throw new RuntimeException("Insufficient");
        
        String emailto = user.getEmail();

        acc.balance -= b.amount;
        repo.save(acc);
        TransactionSynchronizationManager.registerSynchronization(
                new TransactionSynchronization() {
                    @Override
                    public void afterCommit() {
                    emailService.send(emailto, "Bill Paid", "Bill Paid: " + b.amount + "by AccountID: "+ b.accountId);
                    }});
        
        return ("Bill Paid: " + b.amount).getBytes();
    }
}