package com.bank.config;

import com.bank.exception.InsufficientBalanceException;
import com.bank.model.Account;
import com.bank.model.Customer;
import com.bank.model.Transaction;
import com.bank.model.enums.AccountStatus;
import com.bank.model.enums.AccountType;
import com.bank.model.enums.TransactionType;
import com.bank.repository.AccountRepository;
import com.bank.repository.CustomerRepository;
import com.bank.repository.TransactionRepository;
import com.bank.service.TransactionService;
import com.bank.service.strategy.PaymentGateway;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Configuration
public class DataSeeder {

    @Bean
    public CommandLineRunner initData(CustomerRepository customerRepo,
                                      AccountRepository accountRepo,
                                      TransactionRepository transactionRepo,
                                      List<TransactionService> transactionServices,
                                      @Qualifier("UPIGateway") PaymentGateway upiGateway) {
        return args -> {
            System.out.println("========== STARTING OPEN-ENDED EXPERIMENT DEMONSTRATION ==========");
            
            // 1. IS-A relationship & Encapsulation
            System.out.println("\n--- 1. Creating Seed Data (Is-A relationship & Encapsulation) ---");
            Customer customer = new Customer();
            customer.setUserId(UUID.randomUUID().toString());
            customer.setName("Akshay");
            customer.setEmail("akshay@example.com");
            customer.setPassword("securepass");
            customer.setCreatedAt(new Date());
            customer.setCustomerId("CUST-1001");
            customer.setAddress("123 Tech Street, Hubli");
            customer.setDateOfBirth(new Date());
            customer.setKycStatus(true);
            customerRepo.save(customer);
            System.out.println("Customer saved: " + customer.getName());

            // 2. HAS-A relationship
            System.out.println("\n--- 2. HAS-A relationship (Account HAS-A Customer) ---");
            Account acc = new Account();
            acc.setAccountNo("ACC-5001");
            acc.setAccountType(AccountType.SAVINGS);
            acc.setBalance(5000.0);
            acc.setOpenDate(new Date());
            acc.setStatus(AccountStatus.ACTIVE);
            acc.setCustomer(customer);
            accountRepo.save(acc);
            System.out.println("Account created: " + acc.getAccountNo() + " with balance " + acc.getBalance());

            // 3. Design Pattern: Strategy Pattern
            System.out.println("\n--- 3. Strategy Pattern for PaymentGateway ---");
            upiGateway.makePayment(500.0);

            // 4. Run-time polymorphism & Exception Handling
            System.out.println("\n--- 4. Run-time Polymorphism & Exception Handling ---");
            
            Transaction depositTx = new Transaction();
            depositTx.setTransactionId(UUID.randomUUID().toString());
            depositTx.setTransactionType(TransactionType.DEPOSIT);
            depositTx.setAmount(1000.0);
            depositTx.setDate(new Date());
            depositTx.setAccount(acc);

            // Use run-time polymorphism to process transaction
            for(TransactionService service : transactionServices) {
                if(service.processTransaction(acc, depositTx)) {
                    System.out.println("Deposit successful. New balance: " + acc.getBalance());
                    transactionRepo.save(depositTx);
                    break;
                }
            }
            
            // Exception Handling demo
            Transaction withdrawTx = new Transaction();
            withdrawTx.setTransactionId(UUID.randomUUID().toString());
            withdrawTx.setTransactionType(TransactionType.WITHDRAWAL);
            withdrawTx.setAmount(10000.0); // More than balance
            withdrawTx.setDate(new Date());
            withdrawTx.setAccount(acc);

            System.out.println("Attempting to withdraw 10000...");
            for(TransactionService service : transactionServices) {
                try {
                    if(service.processTransaction(acc, withdrawTx)) {
                        transactionRepo.save(withdrawTx);
                        break;
                    }
                } catch (InsufficientBalanceException e) {
                    System.out.println("Exception caught gracefully: " + e.getMessage());
                }
            }

            // Save state
            accountRepo.save(acc);

            // 5. Lambda Expressions
            System.out.println("\n--- 5. Lambda Expression ---");
            List<Transaction> allTx = transactionRepo.findAll();
            System.out.println("All transactions in DB: " + allTx.size());
            
            // Filtering using lambda
            List<Transaction> deposits = allTx.stream()
                .filter(t -> t.getTransactionType() == TransactionType.DEPOSIT)
                .collect(Collectors.toList());
                
            System.out.println("Deposits filtered via Lambda: ");
            deposits.forEach(t -> System.out.println(" -> " + t.getAmount() + " on " + t.getDate()));

            System.out.println("========== DEMONSTRATION COMPLETE ==========\n");
        };
    }
}
