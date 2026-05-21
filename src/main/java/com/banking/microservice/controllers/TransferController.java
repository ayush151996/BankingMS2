package com.banking.microservice.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.banking.microservice.service.TransferService;

@RestController
@RequestMapping("/transfer")
public class TransferController {
    @Autowired public TransferService s;
    @PostMapping public String t(Long f,Long to,Double amt){s.transfer(f,to,amt);return "OK";}    
}