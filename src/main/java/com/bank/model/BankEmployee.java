package com.bank.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "employees")
public class BankEmployee extends User {
    private String employeeId;
    private String department;
    private String designation;

    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    public Customer addCustomer() { return new Customer(); }
    public Account createAccount() { return new Account(); }
    public boolean approveLoan() { return true; }
    public boolean blockAccount() { return true; }
}
