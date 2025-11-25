package util;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseSetup {

    public static void createTables() {
        String createCustomers = "CREATE TABLE IF NOT EXISTS customers (" +
                "id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
                "first_name VARCHAR(100) NOT NULL, " +
                "last_name VARCHAR(100) NOT NULL, " +
                "address VARCHAR(255), " +
                "password VARCHAR(255) NOT NULL" +
                ");";

        // Added employer_company and employer_address for Cheque Accounts
        String createAccounts = "CREATE TABLE IF NOT EXISTS accounts (" +
                "id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
                "account_number BIGINT NOT NULL UNIQUE, " +
                "customer_id BIGINT NOT NULL, " +
                "account_type VARCHAR(20) NOT NULL, " +
                "balance DECIMAL(19,2) NOT NULL DEFAULT 0, " +
                "branch VARCHAR(100), " +
                "employer_company VARCHAR(100), " +
                "employer_address VARCHAR(255), " +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                "FOREIGN KEY (customer_id) REFERENCES customers(id) ON DELETE CASCADE" +
                ");";

        String createTransactions = "CREATE TABLE IF NOT EXISTS transactions (" +
                "id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
                "account_id BIGINT NOT NULL, " +
                "type VARCHAR(20) NOT NULL, " +
                "amount DECIMAL(19,2) NOT NULL, " +
                "tx_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                "description VARCHAR(255), " +
                "FOREIGN KEY (account_id) REFERENCES accounts(id) ON DELETE CASCADE" +
                ");";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            
            stmt.execute(createCustomers);
            stmt.execute(createAccounts);
            stmt.execute(createTransactions);
            System.out.println("Database tables created successfully.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public static void main(String[] args) {
        createTables();
    }
}
