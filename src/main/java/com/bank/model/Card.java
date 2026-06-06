package com.bank.model;

import com.bank.model.enums.CardType;
import com.bank.model.enums.CardStatus;
import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "cards")
public class Card {
    @Id
    private String cardId;
    private String cardNumber;
    
    @Enumerated(EnumType.STRING)
    private CardType cardType;
    
    private Date expiryDate;
    private String cvv;
    
    @Enumerated(EnumType.STRING)
    private CardStatus status;
    
    @ManyToOne
    @JoinColumn(name = "account_no")
    private Account account;

    public String getCardId() { return cardId; }
    public void setCardId(String cardId) { this.cardId = cardId; }
    public String getCardNumber() { return cardNumber; }
    public void setCardNumber(String cardNumber) { this.cardNumber = cardNumber; }
    public CardType getCardType() { return cardType; }
    public void setCardType(CardType cardType) { this.cardType = cardType; }
    public Date getExpiryDate() { return expiryDate; }
    public void setExpiryDate(Date expiryDate) { this.expiryDate = expiryDate; }
    public String getCvv() { return cvv; }
    public void setCvv(String cvv) { this.cvv = cvv; }
    public CardStatus getStatus() { return status; }
    public void setStatus(CardStatus status) { this.status = status; }
    public Account getAccount() { return account; }
    public void setAccount(Account account) { this.account = account; }

    public boolean block() {
        this.status = CardStatus.BLOCKED;
        return true;
    }
    public boolean activate() {
        this.status = CardStatus.ACTIVE;
        return true;
    }
}
