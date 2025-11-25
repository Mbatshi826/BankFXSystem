package model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class SavingsAccount extends Account implements InterestBearing {
    private static final BigDecimal INTEREST_RATE = new BigDecimal("0.0005"); // 0.05%

    public SavingsAccount(long id, long accountNumber, long customerId, BigDecimal balance, String branch, LocalDateTime createdAt) {
        super(id, accountNumber, customerId, "SAVINGS", balance, branch, createdAt);
    }

    public SavingsAccount(long accountNumber, long customerId, BigDecimal balance, String branch) {
        super(accountNumber, customerId, "SAVINGS", balance, branch);
    }

    @Override
    public void deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) > 0) {
            this.balance = this.balance.add(amount);
        }
    }

    @Override
    public void withdraw(BigDecimal amount) throws Exception {
        throw new Exception("Withdrawals are not allowed from Savings Accounts.");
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
