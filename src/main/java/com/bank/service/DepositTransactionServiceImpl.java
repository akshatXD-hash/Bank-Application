package com.bank.service;

import com.bank.model.Account;
import com.bank.model.Transaction;
import com.bank.model.enums.TransactionType;
import org.springframework.stereotype.Service;

@Service
public class DepositTransactionServiceImpl implements TransactionService {

    @Override
    public boolean processTransaction(Account account, Transaction transaction) {
        if (transaction.getTransactionType() == TransactionType.DEPOSIT) {
            account.deposit(transaction.getAmount());
            transaction.setBalanceAfter(account.getBalance());
            return true;
        }
        return false;
    }
}
