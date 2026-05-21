package com.banking.microservice.service;

import java.util.Date;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.banking.microservice.entity.RefreshToken;
import com.banking.microservice.repo.RefreshTokenRepo;

@Service
public class RefreshTokenService {

	@Autowired RefreshTokenRepo repo;
	
	public RefreshToken create(String userid) {
        RefreshToken rt = new RefreshToken();
        rt.token = UUID.randomUUID().toString();
        rt.userId = userid;
        rt.expiryDate = new Date(System.currentTimeMillis() + 900000); 
        return repo.save(rt);
    }
	
	public String validate(String token) {
        RefreshToken rt = repo.findByToken(token).orElseThrow();
        if (rt.expiryDate.before(new Date())) {
            throw new RuntimeException("Expired refresh token");
        }
        return rt.userId;
    }
}
