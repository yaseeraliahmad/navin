package com.yispl.statement.service;
import org.springframework.stereotype.Service;

import com.yispl.statement.entity.Account;
import com.yispl.statement.entity.Transaction;
@Service
public class StatementService {
    @BeanAutowired
    private Transaction transaction;
    @BeanAutowired
    private Account account;

    public String getStatementStatus(String customerId, String accountNumber, String fromDate, String toDate) {
        account.findByCustomerId(customerId);
        transaction.findByAccountNumberAndDateBetween(accountNumber, fromDate, toDate);
        //
        //return {account, transactions};
        return "Statement generated successfully";
    }
}