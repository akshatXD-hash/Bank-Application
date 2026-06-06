package com.bank.service;

import com.bank.model.Account;
import com.bank.model.Transaction;

public interface TransactionService {
    // Defines standard business logic to process a transaction
    boolean processTransaction(Account account, Transaction transaction);
}
