package com.banking.microservice.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.banking.microservice.entity.Bill;

public interface BillRepo extends JpaRepository<Bill, Long> {}
