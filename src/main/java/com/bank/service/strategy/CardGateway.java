package com.bank.service.strategy;

import org.springframework.stereotype.Component;

@Component
public class CardGateway implements PaymentGateway {
    @Override
    public boolean makePayment(double amount) {
        System.out.println("Processing Card Payment of $" + amount);
        return true;
    }
}
