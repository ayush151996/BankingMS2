package com.banking.microservice.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.banking.microservice.service.AccountService;

@RestController
@RequestMapping("/account")
public class AccountController {
    @Autowired public AccountService s;
    @GetMapping("/balance/{id}") public Double b(@PathVariable Long id){return s.balance(id);}    
}
