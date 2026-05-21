package com.banking.microservice.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "supportticket")
public class SupportTicket {
    @Id @GeneratedValue
    public Long id;
   
	public String message;
    public String status;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User u;
    
    public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public User getU() {
		return u;
	}
	public void setU(User u) {
		this.u = u;
	}
}
