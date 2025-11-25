package dao;

import model.*;
import util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;

public class AccountDAO {

    public void createAccount(Account account) throws SQLException {
        String sql = "INSERT INTO accounts (account_number, customer_id, account_type, balance, branch, employer_company, employer_address, created_at) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setLong(1, account.getAccountNumber());
            pstmt.setLong(2, account.getCustomerId());
            pstmt.setString(3, account.getAccountType());
            pstmt.setBigDecimal(4, account.getBalance());
            pstmt.setString(5, account.getBranch());
            
            if (account instanceof ChequeAccount) {
                ChequeAccount ca = (ChequeAccount) account;
                pstmt.setString(6, ca.getEmployerCompany());
                pstmt.setString(7, ca.getEmployerAddress());
            } else {
                pstmt.setNull(6, Types.VARCHAR);
                pstmt.setNull(7, Types.VARCHAR);
            }
            
            pstmt.setTimestamp(8, Timestamp.valueOf(account.getCreatedAt()));
            
            pstmt.executeUpdate();
            
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    account.setId(generatedKeys.getLong(1));
                }
            }
        }
    }

    public List<Account> getAccountsByCustomerId(long customerId) throws SQLException {
        List<Account> accounts = new ArrayList<>();
        String sql = "SELECT * FROM accounts WHERE customer_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setLong(1, customerId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    String type = rs.getString("account_type");
                    long id = rs.getLong("id");
                    long accNum = rs.getLong("account_number");
                    BigDecimal bal = rs.getBigDecimal("balance");
                    String branch = rs.getString("branch");
                    Timestamp created = rs.getTimestamp("created_at");
                    
                    Account acc = null;
                    if ("SAVINGS".equals(type)) {
                        acc = new SavingsAccount(id, accNum, customerId, bal, branch, created.toLocalDateTime());
                    } else if ("INVESTMENT".equals(type)) {
                        acc = new InvestmentAccount(id, accNum, customerId, bal, branch, created.toLocalDateTime());
                    } else if ("CHEQUE".equals(type)) {
                        String empComp = rs.getString("employer_company");
                        String empAddr = rs.getString("employer_address");
                        acc = new ChequeAccount(id, accNum, customerId, bal, branch, created.toLocalDateTime(), empComp, empAddr);
                    }
                    
                    if (acc != null) {
                        accounts.add(acc);
                    }
                }
            }
        }
        return accounts;
    }
    
    public void updateBalance(long accountId, BigDecimal newBalance) throws SQLException {
        String sql = "UPDATE accounts SET balance = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setBigDecimal(1, newBalance);
            pstmt.setLong(2, accountId);
            pstmt.executeUpdate();
        }
    }
}
