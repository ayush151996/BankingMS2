package com.banking.microservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.banking.microservice.entity.User;
import com.banking.microservice.repo.UserRepo;

@Service
public class ProfileService {
    @Autowired UserRepo repo;

    public User update(Long id, User u) {
        User db = repo.findById(id).orElseThrow();
        db.name = u.name;
        db.phone = u.phone;
        return repo.save(db);
    }
}