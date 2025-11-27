package com.example.MiniProject.entity;



import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
public class Transaction {

    

    public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public String getTransactionType() {
		return transactionType;
	}

	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public Account getFromAccount() {
		return fromAccount;
	}

	public void setFromAccount(Account fromAccount) {
		this.fromAccount = fromAccount;
	}

	public Account getToAccount() {
		return toAccount;
	}

	public void setToAccount(Account toAccount) {
		this.toAccount = toAccount;
	}
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String transactionId;

	@NotBlank
    private String transactionType; 
    // DEPOSIT, WITHDRAW, TRANSFER

    @NotNull
    private Double amount;

    private LocalDateTime createdAt;

   
    @ManyToOne
    @JoinColumn(name = "from_account_no", nullable = true)
    private Account fromAccount;

    @ManyToOne
    @JoinColumn(name = "to_account_no", nullable = true)
    private Account toAccount;

    @PrePersist
    public void setTimestamp() {
        createdAt = LocalDateTime.now();
    }

}

