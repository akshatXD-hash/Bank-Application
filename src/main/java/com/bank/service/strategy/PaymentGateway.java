package com.bank.service.strategy;

public interface PaymentGateway {
    boolean makePayment(double amount);
}
