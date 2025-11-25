package model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ChequeAccount extends Account {
    private String employerCompany;
    private String employerAddress;

    public ChequeAccount(long id, long accountNumber, long customerId, BigDecimal balance, String branch, LocalDateTime createdAt, String employerCompany, String employerAddress) {
        super(id, accountNumber, customerId, "CHEQUE", balance, branch, createdAt);
        this.employerCompany = employerCompany;
        this.employerAddress = employerAddress;
    }

    public ChequeAccount(long accountNumber, long customerId, BigDecimal balance, String branch, String employerCompany, String employerAddress) {
        super(accountNumber, customerId, "CHEQUE", balance, branch);
        this.employerCompany = employerCompany;
        this.employerAddress = employerAddress;
    }

    @Override
    public void deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) > 0) {
            this.balance = this.balance.add(amount);
        }
    }

    @Override
    public void withdraw(BigDecimal amount) throws Exception {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new Exception("Withdrawal amount must be positive.");
        }
        if (this.balance.compareTo(amount) < 0) {
            throw new Exception("Insufficient funds.");
        }
        this.balance = this.balance.subtract(amount);
    }

    // Getters for specific Cheque Account fields
    public String getEmployerCompany() { return employerCompany; }
    public String getEmployerAddress() { return employerAddress; }
}
