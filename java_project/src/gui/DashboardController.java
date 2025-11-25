package gui;

import controller.AccountController;
import dao.AccountDAO;
import dao.TransactionDAO;
import model.*;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class DashboardController {

    @FXML private Label welcomeLabel;
    @FXML private Label totalBalanceLabel;
    
    @FXML private TableView<Transaction> transactionsTable;
    @FXML private TableColumn<Transaction, String> dateCol;
    @FXML private TableColumn<Transaction, String> typeCol;
    @FXML private TableColumn<Transaction, String> descCol;
    @FXML private TableColumn<Transaction, BigDecimal> amountCol;

    @FXML private TableView<Account> accountsTable;
    @FXML private TableColumn<Account, Long> accNumCol;
    @FXML private TableColumn<Account, String> accTypeCol;
    @FXML private TableColumn<Account, String> branchCol;
    @FXML private TableColumn<Account, BigDecimal> balCol;

    @FXML private ComboBox<Long> accountSelector;
    @FXML private ComboBox<String> operationTypeSelector;
    @FXML private TextField amountField;

    private Customer currentCustomer;
    private AccountDAO accountDAO = new AccountDAO();
    private TransactionDAO transactionDAO = new TransactionDAO();
    private AccountController accountController = new AccountController();

    public void initData(Customer customer) {
        this.currentCustomer = customer;
        welcomeLabel.setText("Welcome, " + customer.getFirstName());
        
        setupTables();
        setupSelectors();
        refreshData();
    }

    private void setupTables() {
        dateCol.setCellValueFactory(new PropertyValueFactory<>("txDate"));
        typeCol.setCellValueFactory(new PropertyValueFactory<>("type"));
        descCol.setCellValueFactory(new PropertyValueFactory<>("description"));
        amountCol.setCellValueFactory(new PropertyValueFactory<>("amount"));

        accNumCol.setCellValueFactory(new PropertyValueFactory<>("accountNumber"));
        accTypeCol.setCellValueFactory(new PropertyValueFactory<>("accountType"));
        branchCol.setCellValueFactory(new PropertyValueFactory<>("branch"));
        balCol.setCellValueFactory(new PropertyValueFactory<>("balance"));
    }

    private void setupSelectors() {
        operationTypeSelector.getItems().addAll("DEPOSIT", "WITHDRAWAL");
        operationTypeSelector.setValue("DEPOSIT");
    }

    @FXML
    private void handleRefresh() {
        refreshData();
    }

    @FXML
    private void handleLogout() {
        try {
            javafx.scene.Parent root = javafx.fxml.FXMLLoader.load(getClass().getResource("/fxml/login.fxml"));
            javafx.stage.Stage stage = (javafx.stage.Stage) welcomeLabel.getScene().getWindow();
            stage.setScene(new javafx.scene.Scene(root));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleOpenAccount() {
        Dialog<Account> dialog = new Dialog<>();
        dialog.setTitle("Open New Account");
        dialog.setHeaderText("Enter Account Details");
        
        ButtonType openButtonType = new ButtonType("Open", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(openButtonType, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        
        ComboBox<String> typeCombo = new ComboBox<>();
        typeCombo.getItems().addAll("SAVINGS", "INVESTMENT", "CHEQUE");
        typeCombo.setValue("SAVINGS");
        
        TextField depositField = new TextField();
        depositField.setPromptText("Initial Deposit");
        
        grid.add(new Label("Type:"), 0, 0);
        grid.add(typeCombo, 1, 0);
        grid.add(new Label("Deposit:"), 0, 1);
        grid.add(depositField, 1, 1);
        
        dialog.getDialogPane().setContent(grid);
        
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == openButtonType) {
                try {
                    BigDecimal amount = new BigDecimal(depositField.getText());
                    String type = typeCombo.getValue();
                    long accNum = System.currentTimeMillis(); // Mock ID gen
                    
                    if (type.equals("SAVINGS")) {
                        return new SavingsAccount(accNum, currentCustomer.getId(), amount, "Main Branch");
                    } else if (type.equals("INVESTMENT")) {
                        return new InvestmentAccount(accNum, currentCustomer.getId(), amount, "Main Branch");
                    } else {
                        return new ChequeAccount(accNum, currentCustomer.getId(), amount, "Main Branch", "Self", "Home");
                    }
                } catch (Exception e) {
                    showAlert(Alert.AlertType.ERROR, "Error", e.getMessage());
                }
            }
            return null;
        });
        
        Optional<Account> result = dialog.showAndWait();
        result.ifPresent(account -> {
            try {
                accountDAO.createAccount(account);
                refreshData();
                showAlert(Alert.AlertType.INFORMATION, "Success", "Account Opened!");
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    @FXML
    private void handleSubmitTransaction() {
        try {
            Long accId = accountSelector.getValue();
            String type = operationTypeSelector.getValue();
            BigDecimal amount = new BigDecimal(amountField.getText());
            
            if (accId == null) {
                showAlert(Alert.AlertType.WARNING, "Warning", "Please select an account.");
                return;
            }
            
            if (type.equals("DEPOSIT")) {
                accountController.deposit(accId, amount, "Counter Deposit");
                showAlert(Alert.AlertType.INFORMATION, "Success", "Deposit Successful!");
            } else {
                accountController.withdraw(accId, amount, "Counter Withdrawal");
                showAlert(Alert.AlertType.INFORMATION, "Success", "Withdrawal Successful!");
            }
            
            amountField.clear();
            refreshData();
            
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Transaction Failed", e.getMessage());
        }
    }

    private void refreshData() {
        try {
            List<Account> accounts = accountDAO.getAccountsByCustomerId(currentCustomer.getId());
            accountsTable.setItems(FXCollections.observableArrayList(accounts));
            
            accountSelector.getItems().clear();
            BigDecimal total = BigDecimal.ZERO;
            
            for (Account a : accounts) {
                total = total.add(a.getBalance());
                accountSelector.getItems().add(a.getId());
                
                // Load transactions for the first account for display purposes
                // In a real app, we'd probably merge all or have a selector
                List<Transaction> txs = transactionDAO.getTransactionsByAccountId(a.getId());
                transactionsTable.setItems(FXCollections.observableArrayList(txs));
            }
            
            totalBalanceLabel.setText("Total Balance: P " + total.toString());
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
