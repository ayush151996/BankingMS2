package com.banking.microservice.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "bills")
public class Bill {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    public Double amount;
    public String refNo;
    public Long accountId;
}