package com.bank.model;

import com.bank.model.enums.AccountStatus;
import com.bank.model.enums.AccountType;
import com.bank.exception.InsufficientBalanceException;
import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "accounts")
public class Account {
    @Id
    private String accountNo;
    
    @Enumerated(EnumType.STRING)
    private AccountType accountType;
    
    private double balance;
    private Date openDate;
    
    @Enumerated(EnumType.STRING)
    private AccountStatus status;
    
    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    public String getAccountNo() { return accountNo; }
    public void setAccountNo(String accountNo) { this.accountNo = accountNo; }
    
    public AccountType getAccountType() { return accountType; }
    public void setAccountType(AccountType accountType) { this.accountType = accountType; }
    
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
    
    public Date getOpenDate() { return openDate; }
    public void setOpenDate(Date openDate) { this.openDate = openDate; }
    
    public AccountStatus getStatus() { return status; }
    public void setStatus(AccountStatus status) { this.status = status; }
    
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    public boolean deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            return true;
        }
        return false;
    }

    public boolean withdraw(double amount) {
        if (amount > this.balance) {
            throw new InsufficientBalanceException("Insufficient balance for account: " + this.accountNo);
        }
        this.balance -= amount;
        return true;
    }
    
    public boolean close() {
        this.status = AccountStatus.CLOSED;
        return true;
    }
}
