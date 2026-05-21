package com.banking.microservice.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import com.banking.microservice.entity.Account;
import com.banking.microservice.entity.Transaction;
import com.banking.microservice.repo.AccountRepo;
import com.banking.microservice.repo.TxnRepo;

@Service
public class TransferService {
    @Autowired AccountRepo accRepo;
    @Autowired TxnRepo txnRepo;
    @Autowired EmailService emailService;

    @Transactional
    public void transfer(Long from, Long to, Double amt) {
        Account a = accRepo.findById(from).orElseThrow();
        Account b = accRepo.findById(to).orElseThrow();

        if (a.balance < amt) {
        	throw new RuntimeException("Insufficient");
        //	return ResponseEntity.internalServerError().body("Insufficient Funds");
        }

        a.balance -= amt;
        b.balance += amt;

        accRepo.save(a);
        accRepo.save(b);

        Transaction t = new Transaction();
        t.amount = amt;
        t.type = "TRANSFER";
        t.date = LocalDateTime.now();
        t.sender = from;
        t.receiver = to;

        txnRepo.save(t);
        
        TransactionSynchronizationManager.registerSynchronization(
                new TransactionSynchronization() {
                    @Override
                    public void afterCommit() {  
                        String senderEmail = a.getUser().email;
                        String receiverEmail = b.getUser().email;
                        emailService.send(
                                senderEmail,
                                "Debit Alert",
                                "Amount debited: " + amt + " to account: " + to
                        );

                        emailService.send(
                                receiverEmail,
                                "Credit Alert",
                                "Amount credited: " + amt + " from account: " + from
                        );
                    }});
        }}
                