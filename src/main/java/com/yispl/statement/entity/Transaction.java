package com.yispl.statement.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String AccountNumber;
    private String Date;
    private String Description;
    private String TransactionType;
    private Float Amount;
    private Float Balance;
    // Getters and Setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getAccountNumber() {
        return AccountNumber;
    }
    public void setAccountNumber(String accountNumber) {
        AccountNumber = accountNumber;
    }
    public String getDate() {
        return Date;
    }
    public void setDate(String date) {
        Date = date;
    }
    public String getDescription() {
        return Description;
    }
    public void setDescription(String description) {
        Description = description;
    }
    public String getTransactionType() {
        return TransactionType;
    }
    public void setTransactionType(String transactionType) {
        this.TransactionType = transactionType;
    }
    public Float getAmount() {
        return Amount;
    }
    public void setAmount(Float amount) {
        Amount = amount;
    }
    public Float getBalance() {
        return Balance;
    }
    public void setBalance(Float balance) {
        Balance = balance;
    }
    public Transaction() {
        return;
    }
    public Transaction(String accountNumber, String date, String description, String transactionType,
            Float amount, Float balance) {
        super();
        AccountNumber = accountNumber;
        Date = date;
        Description = description;
        this.TransactionType = transactionType;
        Amount = amount;
        Balance = balance;
    }
    public Transaction findByAccountNumberAndDateBetween(String accountNumber, String fromDate, String toDate) {
        // TODO Auto-generated method stub
        return null;
    }
    public Transaction insertTransaction(long id, String accountNumber, String date, String description, String transactionType,
            Float amount, Float balance) {
        // TODO Auto-generated method stub
        return null;
    }
}
