package com.banking.microservice.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.banking.microservice.entity.User;
import com.banking.microservice.service.ProfileService;

@RestController
@RequestMapping("/profile")
class ProfileController {
    @Autowired public ProfileService s;

    @PutMapping("/{id}")
    public User update(@PathVariable Long id, @RequestBody User u) {
        return s.update(id, u);
    }
}