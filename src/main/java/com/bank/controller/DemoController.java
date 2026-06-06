package com.bank.controller;

import com.bank.exception.InsufficientBalanceException;
import com.bank.model.*;
import com.bank.model.enums.*;
import com.bank.repository.*;
import com.bank.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class DemoController {

    @Autowired private AccountRepository accountRepository;
    @Autowired private TransactionRepository transactionRepository;
    @Autowired private LoanRepository loanRepository;
    @Autowired private CardRepository cardRepository;
    @Autowired private PaymentRepository paymentRepository;
    @Autowired private NotificationRepository notificationRepository;
    @Autowired private List<TransactionService> transactionServices;

    private void createNotification(User user, String message) {
        if (user == null) return;
        Notification n = new Notification();
        n.setNotificationId(UUID.randomUUID().toString());
        n.setMessage(message);
        n.setSentOn(new Date());
        n.setRead(false);
        n.setUser(user);
        notificationRepository.save(n);
    }

    @GetMapping("/accounts")
    public ResponseEntity<List<Account>> getAllAccounts() {
        return ResponseEntity.ok(accountRepository.findAll());
    }

    @PostMapping("/accounts/{accountNo}/deposit")
    public ResponseEntity<?> deposit(@PathVariable String accountNo, @RequestBody Map<String, Double> payload) {
        Account acc = accountRepository.findById(accountNo).orElseThrow();
        double amount = payload.get("amount");
        Transaction tx = new Transaction();
        tx.setTransactionId(UUID.randomUUID().toString());
        tx.setTransactionType(TransactionType.DEPOSIT);
        tx.setAmount(amount);
        tx.setDate(new Date());
        tx.setDescription("Deposit");
        tx.setAccount(acc);

        for (TransactionService service : transactionServices) {
            if (service.processTransaction(acc, tx)) {
                transactionRepository.save(tx);
                accountRepository.save(acc);
                createNotification(acc.getCustomer(), "Deposit of $" + amount + " successful.");
                return ResponseEntity.ok(acc);
            }
        }
        return ResponseEntity.badRequest().body(Map.of("error", "Failed to process deposit"));
    }

    @PostMapping("/accounts/{accountNo}/withdraw")
    public ResponseEntity<?> withdraw(@PathVariable String accountNo, @RequestBody Map<String, Double> payload) {
        Account acc = accountRepository.findById(accountNo).orElseThrow();
        double amount = payload.get("amount");
        Transaction tx = new Transaction();
        tx.setTransactionId(UUID.randomUUID().toString());
        tx.setTransactionType(TransactionType.WITHDRAWAL);
        tx.setAmount(amount);
        tx.setDate(new Date());
        tx.setDescription("Withdrawal");
        tx.setAccount(acc);

        try {
            for (TransactionService service : transactionServices) {
                if (service.processTransaction(acc, tx)) {
                    transactionRepository.save(tx);
                    accountRepository.save(acc);
                    createNotification(acc.getCustomer(), "Withdrawal of $" + amount + " successful.");
                    return ResponseEntity.ok(acc);
                }
            }
        } catch (InsufficientBalanceException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
        return ResponseEntity.badRequest().body(Map.of("error", "Failed to process withdrawal"));
    }

    @GetMapping("/accounts/{accountNo}/transactions")
    public ResponseEntity<List<Transaction>> getTransactions(@PathVariable String accountNo) {
        return ResponseEntity.ok(transactionRepository.findByAccount_AccountNo(accountNo));
    }

    @PostMapping("/accounts/{accountNo}/transfer")
    public ResponseEntity<?> transfer(@PathVariable String accountNo, @RequestBody Map<String, Object> payload) {
        String toAccountNo = (String) payload.get("toAccountNo");
        double amount = Double.parseDouble(payload.get("amount").toString());

        Account fromAcc = accountRepository.findById(accountNo).orElse(null);
        Account toAcc = accountRepository.findById(toAccountNo).orElse(null);

        if (fromAcc == null) {
            return ResponseEntity.badRequest().body(Map.of("error", "Source account not found"));
        }
        if (toAcc == null) {
            return ResponseEntity.badRequest().body(Map.of("error", "Target account not found"));
        }

        if (fromAcc.getBalance() < amount) {
            return ResponseEntity.badRequest().body(Map.of("error", "Insufficient balance"));
        }

        fromAcc.withdraw(amount);
        toAcc.deposit(amount);

        Transaction txOut = new Transaction();
        txOut.setTransactionId(UUID.randomUUID().toString());
        txOut.setTransactionType(TransactionType.WITHDRAWAL);
        txOut.setAmount(amount);
        txOut.setDate(new Date());
        txOut.setDescription("Transfer to " + toAccountNo);
        txOut.setAccount(fromAcc);

        Transaction txIn = new Transaction();
        txIn.setTransactionId(UUID.randomUUID().toString());
        txIn.setTransactionType(TransactionType.DEPOSIT);
        txIn.setAmount(amount);
        txIn.setDate(new Date());
        txIn.setDescription("Transfer from " + accountNo);
        txIn.setAccount(toAcc);

        transactionRepository.save(txOut);
        transactionRepository.save(txIn);
        accountRepository.save(fromAcc);
        accountRepository.save(toAcc);

        createNotification(fromAcc.getCustomer(), "Transferred $" + amount + " to account " + toAccountNo);
        createNotification(toAcc.getCustomer(), "Received $" + amount + " from account " + accountNo);

        return ResponseEntity.ok(Map.of("message", "Transfer successful"));
    }

    @GetMapping("/accounts/{accountNo}/cards")
    public ResponseEntity<List<Card>> getCards(@PathVariable String accountNo) {
        return ResponseEntity.ok(cardRepository.findByAccount_AccountNo(accountNo));
    }

    @PostMapping("/accounts/{accountNo}/cards")
    public ResponseEntity<Card> issueCard(@PathVariable String accountNo) {
        Account acc = accountRepository.findById(accountNo).orElseThrow();
        Card card = new Card();
        card.setCardId(UUID.randomUUID().toString());
        card.setCardNumber("4000 1234 " + (1000 + (int)(Math.random() * 9000)) + " " + (1000 + (int)(Math.random() * 9000)));
        card.setCardType(CardType.CREDIT);
        card.setStatus(CardStatus.ACTIVE);
        card.setAccount(acc);
        card.setCvv("123");
        card.setExpiryDate(new Date(System.currentTimeMillis() + 100000000000L));
        cardRepository.save(card);
        
        createNotification(acc.getCustomer(), "New " + card.getCardType() + " card issued successfully.");
        return ResponseEntity.ok(card);
    }

    @PostMapping("/cards/{cardId}/block")
    public ResponseEntity<?> blockCard(@PathVariable String cardId) {
        Card card = cardRepository.findById(cardId).orElseThrow();
        card.block();
        cardRepository.save(card);
        
        createNotification(card.getAccount().getCustomer(), "Your card ending in " + card.getCardNumber().substring(card.getCardNumber().length() - 4) + " has been blocked.");
        return ResponseEntity.ok(Map.of("message", "Card blocked"));
    }

    @GetMapping("/accounts/{accountNo}/loans")
    public ResponseEntity<List<Loan>> getLoans(@PathVariable String accountNo) {
        return ResponseEntity.ok(loanRepository.findByAccount_AccountNo(accountNo));
    }

    @PostMapping("/accounts/{accountNo}/loan")
    public ResponseEntity<?> applyLoan(@PathVariable String accountNo, @RequestBody Map<String, Object> payload) {
        Account acc = accountRepository.findById(accountNo).orElseThrow();
        double amount = Double.parseDouble(payload.get("amount").toString());
        String typeStr = (String) payload.getOrDefault("type", "PERSONAL");
        
        Loan loan = new Loan();
        loan.setLoanId(UUID.randomUUID().toString());
        loan.setLoanType(LoanType.valueOf(typeStr));
        loan.setAmount(amount);
        loan.setInterestRate(10.5);
        loan.setStartDate(new Date());
        loan.setStatus(LoanStatus.APPROVED);
        loan.setAccount(acc);
        loanRepository.save(loan);

        Transaction tx = new Transaction();
        tx.setTransactionId(UUID.randomUUID().toString());
        tx.setTransactionType(TransactionType.DEPOSIT);
        tx.setAmount(amount);
        tx.setDate(new Date());
        tx.setDescription("Loan Disbursement: " + typeStr);
        tx.setAccount(acc);
        
        acc.deposit(amount);
        transactionRepository.save(tx);
        accountRepository.save(acc);
        
        createNotification(acc.getCustomer(), "Your " + typeStr + " loan application for $" + amount + " has been approved.");

        return ResponseEntity.ok(loan);
    }

    @PostMapping("/loans/{loanId}/pay")
    public ResponseEntity<?> payLoan(@PathVariable String loanId, @RequestBody Map<String, Double> payload) {
        Loan loan = loanRepository.findById(loanId).orElseThrow();
        double amount = payload.get("amount");
        Account acc = loan.getAccount();
        
        if (acc.getBalance() < amount) {
            return ResponseEntity.badRequest().body(Map.of("error", "Insufficient balance to pay loan"));
        }
        
        acc.withdraw(amount);
        loan.setAmount(Math.max(0, loan.getAmount() - amount));
        // Simple logic for demo
        if(loan.getAmount() == 0) loan.setStatus(LoanStatus.REJECTED); 

        Transaction tx = new Transaction();
        tx.setTransactionId(UUID.randomUUID().toString());
        tx.setTransactionType(TransactionType.WITHDRAWAL);
        tx.setAmount(amount);
        tx.setDate(new Date());
        tx.setDescription("Loan EMI Payment");
        tx.setAccount(acc);

        transactionRepository.save(tx);
        accountRepository.save(acc);
        loanRepository.save(loan);

        createNotification(acc.getCustomer(), "EMI payment of $" + amount + " for your loan was successful.");

        return ResponseEntity.ok(loan);
    }

    @GetMapping("/accounts/{accountNo}/payments")
    public ResponseEntity<List<Payment>> getPayments(@PathVariable String accountNo) {
        return ResponseEntity.ok(paymentRepository.findByTransaction_Account_AccountNo(accountNo));
    }

    @PostMapping("/accounts/{accountNo}/payments")
    public ResponseEntity<?> makePayment(@PathVariable String accountNo, @RequestBody Map<String, Object> payload) {
        Account acc = accountRepository.findById(accountNo).orElseThrow();
        double amount = Double.parseDouble(payload.get("amount").toString());
        String gateway = (String) payload.getOrDefault("gateway", "UPI");

        if (acc.getBalance() < amount) {
            return ResponseEntity.badRequest().body(Map.of("error", "Insufficient balance for payment"));
        }

        acc.withdraw(amount);
        
        Transaction tx = new Transaction();
        tx.setTransactionId(UUID.randomUUID().toString());
        tx.setTransactionType(TransactionType.WITHDRAWAL);
        tx.setAmount(amount);
        tx.setDate(new Date());
        tx.setDescription("Payment via " + gateway);
        tx.setAccount(acc);
        transactionRepository.save(tx);
        
        Payment payment = new Payment();
        payment.setPaymentId(UUID.randomUUID().toString());
        payment.setAmount(amount);
        payment.setPaymentDate(new Date());
        try {
            payment.setMethod(PaymentMethod.valueOf(gateway));
        } catch (Exception e) {
            payment.setMethod(PaymentMethod.CARD);
        }
        payment.setStatus(PaymentStatus.SUCCESS);
        payment.setTransaction(tx);
        paymentRepository.save(payment);
        
        accountRepository.save(acc);
        
        createNotification(acc.getCustomer(), "External payment of $" + amount + " via " + gateway + " was processed successfully.");

        return ResponseEntity.ok(payment);
    }

    @GetMapping("/notifications")
    public ResponseEntity<List<Notification>> getNotifications() {
        return ResponseEntity.ok(notificationRepository.findAll());
    }
}
