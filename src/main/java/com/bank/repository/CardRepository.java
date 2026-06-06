package com.bank.repository;

import com.bank.model.Card;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CardRepository extends JpaRepository<Card, String> {
    java.util.List<Card> findByAccount_AccountNo(String accountNo);
}
