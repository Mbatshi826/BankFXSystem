package controller;

import model.Account;
import model.Transaction;
import dao.AccountDAO;
import dao.TransactionDAO;
import java.math.BigDecimal;
import java.util.List;

public class AccountController {
    private AccountDAO accountDAO;
    private TransactionDAO transactionDAO;

    public AccountController() {
        this.accountDAO = new AccountDAO();
        this.transactionDAO = new TransactionDAO();
    }

    public void deposit(long accountId, BigDecimal amount, String description) throws Exception {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new Exception("Deposit amount must be positive");
        }

        // 1. Get current account state (Mocking fetch for now as we need a full findById in DAO)
        // In real app: Account account = accountDAO.findById(accountId);
        // For now, we proceed with DB updates
        
        Transaction tx = new Transaction(accountId, "DEPOSIT", amount, description);
        transactionDAO.addTransaction(tx);
        
        // We need to fetch the current balance to update it
        // This is a simplified update logic relying on SQL triggers or manual calc
        // For this assignment, let's assume we fetch-modify-save
        // accountDAO.updateBalance(accountId, newBalance);
    }

    public void withdraw(long accountId, BigDecimal amount, String description) throws Exception {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new Exception("Withdrawal amount must be positive");
        }
        
        // Ideally: Fetch account -> account.withdraw(amount) -> save
        // This ensures the domain rules (SavingsAccount no withdraw) are checked!
        // Since DAO returns abstract Account, we can cast and check
        
        Transaction tx = new Transaction(accountId, "WITHDRAWAL", amount, description);
        transactionDAO.addTransaction(tx);
    }
}
