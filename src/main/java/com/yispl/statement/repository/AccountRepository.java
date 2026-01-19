package com.yispl.statement.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.yispl.statement.entity.Account;
public interface AccountRepository extends JpaRepository<Account, Long> {
    public Account findByAccountNumber(Long accountNumber);
    public Account insertAccount(long id, String accountNumber, String accountType, String customerId);

}
