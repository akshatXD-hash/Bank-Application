package com.bank.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "admins")
public class Admin extends User {
    private String adminId;

    public String getAdminId() { return adminId; }
    public void setAdminId(String adminId) { this.adminId = adminId; }

    public BankEmployee addEmployee() { return new BankEmployee(); }
    public void manageUsers() {}
    public void generateReports() {}
    public void systemSettings() {}
}
