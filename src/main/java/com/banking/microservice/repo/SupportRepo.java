package com.banking.microservice.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.banking.microservice.entity.SupportTicket;

public interface SupportRepo extends JpaRepository<SupportTicket, Long> {}
