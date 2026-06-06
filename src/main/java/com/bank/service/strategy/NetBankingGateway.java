package com.bank.service.strategy;

import org.springframework.stereotype.Component;

@Component
public class NetBankingGateway implements PaymentGateway {
    @Override
    public boolean makePayment(double amount) {
        System.out.println("Processing Net Banking Payment of $" + amount);
        return true;
    }
}
