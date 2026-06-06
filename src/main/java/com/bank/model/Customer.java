package com.bank.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "customers")
public class Customer extends User {
    private String customerId;
    private String address;
    private Date dateOfBirth;
    private boolean kycStatus;
    
    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    
    public Date getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(Date dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    
    public boolean isKycStatus() { return kycStatus; }
    public void setKycStatus(boolean kycStatus) { this.kycStatus = kycStatus; }
    
    public Account openAccount() {
        System.out.println("Opening account for " + this.getName());
        return null;
    }
    
    public List<Account> viewAccounts() {
        return null; 
    }
    
    public boolean transferMoney() {
        return true;
    }
    
    public void applyLoan() {
        System.out.println("Loan application submitted for " + this.getName());
    }
    
    public boolean closeAccount() {
        return true;
    }
}
