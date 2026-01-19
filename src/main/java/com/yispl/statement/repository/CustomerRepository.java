package com.yispl.statement.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.yispl.statement.entity.Customer;
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    public Customer findByCustomerId(Long customerId);
    public Customer insertCustomer(Long customerId, String name, String email, String phoneNumber, String address);
}
