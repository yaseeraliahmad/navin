package com.yispl.statement.entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Entity;

@Entity
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long accountNumber;
    private String accountType;
    private String customerId;
    
    // Getters and Setters
    public Long getAccountNumber() {
        return accountNumber;
    }
    public void setAccountNumber(Long accountNumber) {
        this.accountNumber = accountNumber;
    }
    public String getAccountType() {
        return accountType;
    }
    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }
    public String getCustomerId() {
        return customerId;
    }
    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }
    public Account() {
        return;
    }
    public Account(Long accountNumber, String accountType, String customerId) {
        super();
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.customerId = customerId;
    }
    public Account findByCustomerId(String customerId) {
        // TODO Auto-generated method stub
        return null;
    }
    public Account insertAccount(long id, String accountNumber, String accountType, String customerId) {
        // TODO Auto-generated method stub
        return null;
    }
}