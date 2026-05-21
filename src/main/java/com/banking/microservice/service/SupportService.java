package com.banking.microservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import com.banking.microservice.entity.SupportTicket;
import com.banking.microservice.repo.SupportRepo;

@Service
public class SupportService {
    @Autowired SupportRepo repo;
    @Autowired EmailService emailService;
    public SupportTicket create(SupportTicket t) {
        t.status = "OPEN";
        SupportTicket s = repo.save(t);
        
        TransactionSynchronizationManager.registerSynchronization(
                new TransactionSynchronization() {
                    @Override
                    public void afterCommit() {
                    	emailService.send(t.getU().getEmail(), "Ticket created Successfully", "Your Ticket got generated successfully with Ref :"+ t.getId());
                    }});
        return s;
                    }
    }


