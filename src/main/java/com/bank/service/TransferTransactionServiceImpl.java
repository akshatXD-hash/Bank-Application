package com.bank.service;

import com.bank.model.Account;
import com.bank.model.Transaction;
import com.bank.model.enums.TransactionType;
import org.springframework.stereotype.Service;

@Service
public class TransferTransactionServiceImpl implements TransactionService {

    @Override
    public boolean processTransaction(Account account, Transaction transaction) {
        if (transaction.getTransactionType() == TransactionType.TRANSFER) {
            System.out.println("Processing Transfer Transaction for Account: " + account.getAccountNo());
            return account.withdraw(transaction.getAmount());
        }
        return false;
    }
}
