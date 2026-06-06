package com.bank.service;

import com.bank.exception.InsufficientBalanceException;
import com.bank.model.Account;
import com.bank.model.Transaction;
import com.bank.model.enums.TransactionType;
import org.springframework.stereotype.Service;

@Service
public class WithdrawalTransactionServiceImpl implements TransactionService {

    @Override
    public boolean processTransaction(Account account, Transaction transaction) {
        if (transaction.getTransactionType() == TransactionType.WITHDRAWAL) {
            try {
                account.withdraw(transaction.getAmount());
                transaction.setBalanceAfter(account.getBalance());
                return true;
            } catch (InsufficientBalanceException ex) {
                // Exception handling handled here or propagated
                System.out.println("Exception caught: " + ex.getMessage());
                throw ex; // Re-throw to show how it's handled at upper levels
            }
        }
        return false;
    }
}
