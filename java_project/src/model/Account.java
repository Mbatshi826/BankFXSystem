package model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public abstract class Account {
    protected long id;
    protected long accountNumber;
    protected long customerId;
    protected String accountType;
    protected BigDecimal balance;
    protected String branch;
    protected LocalDateTime createdAt;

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

    public abstract void deposit(BigDecimal amount);
    public abstract void withdraw(BigDecimal amount) throws Exception;

    // Getters and Setters
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public long getAccountNumber() { return accountNumber; }
    public long getCustomerId() { return customerId; }
    public String getAccountType() { return accountType; }
    public BigDecimal getBalance() { return balance; }
    public String getBranch() { return branch; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    
    public void setBalance(BigDecimal balance) { this.balance = balance; }
}
