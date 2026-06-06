package com.bank.service.strategy;

import org.springframework.stereotype.Component;

@Component
public class UPIGateway implements PaymentGateway {
    @Override
    public boolean makePayment(double amount) {
        System.out.println("Processing UPI Payment of $" + amount);
        // Add UPI specific payment processing logic here
        return true;
    }
}
