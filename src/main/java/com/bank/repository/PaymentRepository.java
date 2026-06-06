package com.bank.repository;

import com.bank.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, String> {
    java.util.List<Payment> findByTransaction_Account_AccountNo(String accountNo);
}
