package com.banking.microservice.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.banking.microservice.entity.Transaction;

public interface TxnRepo extends JpaRepository<Transaction, Long> {}
