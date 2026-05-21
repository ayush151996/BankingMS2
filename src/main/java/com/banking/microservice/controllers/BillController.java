package com.banking.microservice.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.banking.microservice.entity.Bill;
import com.banking.microservice.service.BillService;

@RestController
@RequestMapping("/bill")
public class BillController {
    @Autowired public BillService s;
    @PostMapping public byte[] p(@RequestBody Bill b){return s.pay(b);}    
}
