package model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Account {
    private long id;
    private long accountNumber;
    private long customerId;
    private String accountType; // SAVINGS, INVESTMENT, CHEQUE
    private BigDecimal balance;
    private String branch;
    private LocalDateTime createdAt;

    public Account(long id, long accountNumber, long customerId, String accountType, BigDecimal balance, String branch, LocalDateTime createdAt) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.customerId = customerId;
        this.accountType = accountType;
        this.balance = balance;
        this.branch = branch;
        this.createdAt = createdAt;
    }

    public Account(long accountNumber, long customerId, String accountType, BigDecimal balance, String branch) {
        this.accountNumber = accountNumber;
        this.customerId = customerId;
        this.accountType = accountType;
        this.balance = balance;
        this.branch = branch;
        this.createdAt = LocalDateTime.now();
    }

    // Getters and Setters
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public long getAccountNumber() { return accountNumber; }
    public void setAccountNumber(long accountNumber) { this.accountNumber = accountNumber; }

    public long getCustomerId() { return customerId; }
    public void setCustomerId(long customerId) { this.customerId = customerId; }

    public String getAccountType() { return accountType; }
    public void setAccountType(String accountType) { this.accountType = accountType; }

    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }

    public String getBranch() { return branch; }
    public void setBranch(String branch) { this.branch = branch; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
