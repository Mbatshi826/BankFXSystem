package controller;

import model.Account;
import model.Transaction;
import dao.AccountDAO;
import dao.TransactionDAO;
import java.math.BigDecimal;
import java.sql.SQLException;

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

        // In a real app, this should be transactional
        Account account = null; // Fetch account logic here...
        // Since we don't have a full getAccountById in DAO yet, let's assume we have the balance
        // For now, this is a template for the controller logic
        
        Transaction tx = new Transaction(accountId, "DEPOSIT", amount, description);
        transactionDAO.addTransaction(tx);
        
        // Update balance logic would go here
        // account.setBalance(account.getBalance().add(amount));
        // accountDAO.updateBalance(accountId, account.getBalance());
    }

    public void withdraw(long accountId, BigDecimal amount, String description) throws Exception {
        // Validation logic (check balance, check account type)
        Transaction tx = new Transaction(accountId, "WITHDRAWAL", amount, description);
        transactionDAO.addTransaction(tx);
        
        // Update balance logic
    }
}
