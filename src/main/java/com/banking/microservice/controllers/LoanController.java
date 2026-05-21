package com.banking.microservice.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.banking.microservice.entity.Loan;
import com.banking.microservice.service.LoanService;

@RestController
@RequestMapping("/loan")
public class LoanController {
    @Autowired public LoanService s;
    @PostMapping public Loan a(@RequestBody Loan l){return s.apply(l);}    
}