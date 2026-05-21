package com.banking.microservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.banking.microservice.repo.AccountRepo;

@Service
public class AccountService {
    @Autowired AccountRepo repo;

    @Cacheable("balance")
    public Double balance(Long id) {
        return repo.findById(id).orElseThrow().balance;
    }
}