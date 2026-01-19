package com.yispl.statement.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository; 
import com.yispl.statement.entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    //date less date between fromDate and toDate
    public List<Transaction> findByAccountNumberAndDateBetween(String accountNumber, String fromDate, String toDate);
    public Transaction insertTransaction(long id, String accountNumber, String date, String description, String transactionType,
            Float amount, Float balance);
}