package model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transaction {
    private long id;
    private long accountId;
    private String type; // DEPOSIT, WITHDRAWAL, INTEREST
    private BigDecimal amount;
    private LocalDateTime txDate;
    private String description;

    public Transaction(long id, long accountId, String type, BigDecimal amount, LocalDateTime txDate, String description) {
        this.id = id;
        this.accountId = accountId;
        this.type = type;
        this.amount = amount;
        this.txDate = txDate;
        this.description = description;
    }

    public Transaction(long accountId, String type, BigDecimal amount, String description) {
        this.accountId = accountId;
        this.type = type;
        this.amount = amount;
        this.txDate = LocalDateTime.now();
        this.description = description;
    }

    // Getters and Setters
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public long getAccountId() { return accountId; }
    public void setAccountId(long accountId) { this.accountId = accountId; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public LocalDateTime getTxDate() { return txDate; }
    public void setTxDate(LocalDateTime txDate) { this.txDate = txDate; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
