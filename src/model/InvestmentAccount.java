package model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class InvestmentAccount extends Account implements InterestBearing {
    private static final BigDecimal INTEREST_RATE = new BigDecimal("0.05"); // 5%
    private static final BigDecimal MIN_OPENING_DEPOSIT = new BigDecimal("500.00");

    public InvestmentAccount(long id, long accountNumber, long customerId, BigDecimal balance, String branch, LocalDateTime createdAt) {
        super(id, accountNumber, customerId, "INVESTMENT", balance, branch, createdAt);
    }

    public InvestmentAccount(long accountNumber, long customerId, BigDecimal balance, String branch) throws Exception {
        super(accountNumber, customerId, "INVESTMENT", balance, branch);
        if (balance.compareTo(MIN_OPENING_DEPOSIT) < 0) {
            throw new Exception("Minimum initial deposit of BWP 500.00 required for Investment Account.");
        }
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

    @Override
    public void calculateInterest() {
        BigDecimal interest = this.balance.multiply(INTEREST_RATE);
        this.balance = this.balance.add(interest);
    }

    @Override
    public BigDecimal getInterestRate() {
        return INTEREST_RATE;
    }
}
