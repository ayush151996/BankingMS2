package com.banking.microservice.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.banking.microservice.entity.SupportTicket;
import com.banking.microservice.service.SupportService;

@RestController
@RequestMapping("/support")
public class SupportController {
    @Autowired public SupportService s;
    @PostMapping public SupportTicket c(@RequestBody SupportTicket t){return s.create(t);}    
}
