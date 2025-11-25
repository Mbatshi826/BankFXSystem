package gui;

import controller.AccountController;
import dao.AccountDAO;
import dao.CustomerDAO;
import dao.TransactionDAO;
import model.*;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class BankingSystem extends Application {

    private long currentCustomerId; // Set this after login
    private AccountDAO accountDAO = new AccountDAO();
    private TransactionDAO transactionDAO = new TransactionDAO();
    private AccountController accountController = new AccountController();

    private Label totalBalanceLabel;
    private TableView<Account> accountsTable;
    private TableView<Transaction> transactionsTable;

    public BankingSystem(long customerId) {
        this.currentCustomerId = customerId;
    }

    // Default constructor for testing
    public BankingSystem() {
        this.currentCustomerId = 1; 
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("CSE202 Banking System - Dashboard");

        BorderPane root = new BorderPane();
        
        // --- Header ---
        HBox header = new HBox();
        header.setPadding(new Insets(15, 12, 15, 12));
        header.setSpacing(10);
        header.setStyle("-fx-background-color: #336699;");

        Label titleLabel = new Label("CSE202 Banking System");
        titleLabel.setStyle("-fx-text-fill: white; -fx-font-size: 20px; -fx-font-weight: bold;");
        header.getChildren().add(titleLabel);
        
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        header.getChildren().add(spacer);
        
        Button logoutBtn = new Button("Logout");
        logoutBtn.setOnAction(e -> {
            new LoginView().start(new Stage());
            primaryStage.close();
        });
        header.getChildren().add(logoutBtn);

        root.setTop(header);

        // --- Tabs ---
        TabPane tabPane = new TabPane();
        
        Tab dashboardTab = new Tab("Dashboard", createDashboardContent());
        dashboardTab.setClosable(false);
        
        Tab accountsTab = new Tab("My Accounts", createAccountsContent());
        accountsTab.setClosable(false);
        
        Tab operationsTab = new Tab("Deposit / Withdraw", createOperationsContent());
        operationsTab.setClosable(false);

        tabPane.getTabs().addAll(dashboardTab, accountsTab, operationsTab);
        root.setCenter(tabPane);

        Scene scene = new Scene(root, 1000, 700);
        primaryStage.setScene(scene);
        primaryStage.show();
        
        refreshData();
    }

    private VBox createDashboardContent() {
        VBox vbox = new VBox(20);
        vbox.setPadding(new Insets(20));
        
        Label welcomeLabel = new Label("Financial Overview");
        welcomeLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        
        totalBalanceLabel = new Label("Total Balance: P 0.00");
        totalBalanceLabel.setStyle("-fx-font-size: 18px; -fx-text-fill: #2563eb;");

        // Recent Transactions Table
        Label historyLabel = new Label("Recent Transactions");
        historyLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        
        transactionsTable = new TableView<>();
        TableColumn<Transaction, String> typeCol = new TableColumn<>("Type");
        typeCol.setCellValueFactory(new PropertyValueFactory<>("type"));
        
        TableColumn<Transaction, BigDecimal> amountCol = new TableColumn<>("Amount");
        amountCol.setCellValueFactory(new PropertyValueFactory<>("amount"));
        
        TableColumn<Transaction, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(new PropertyValueFactory<>("txDate"));
        
        TableColumn<Transaction, String> descCol = new TableColumn<>("Description");
        descCol.setCellValueFactory(new PropertyValueFactory<>("description"));
        
        transactionsTable.getColumns().addAll(dateCol, typeCol, amountCol, descCol);
        transactionsTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        vbox.getChildren().addAll(welcomeLabel, totalBalanceLabel, new Separator(), historyLabel, transactionsTable);
        return vbox;
    }

    private VBox createAccountsContent() {
        VBox vbox = new VBox(20);
        vbox.setPadding(new Insets(20));

        HBox controls = new HBox(10);
        Button refreshBtn = new Button("Refresh List");
        refreshBtn.setOnAction(e -> refreshData());
        
        Button openAccountBtn = new Button("Open New Account");
        openAccountBtn.setOnAction(e -> showOpenAccountDialog());
        
        controls.getChildren().addAll(refreshBtn, openAccountBtn);

        accountsTable = new TableView<>();
        TableColumn<Account, Long> accNumCol = new TableColumn<>("Account Number");
        accNumCol.setCellValueFactory(new PropertyValueFactory<>("accountNumber"));
        
        TableColumn<Account, String> typeCol = new TableColumn<>("Type");
        typeCol.setCellValueFactory(new PropertyValueFactory<>("accountType"));
        
        TableColumn<Account, BigDecimal> balCol = new TableColumn<>("Balance");
        balCol.setCellValueFactory(new PropertyValueFactory<>("balance"));
        
        TableColumn<Account, String> branchCol = new TableColumn<>("Branch");
        branchCol.setCellValueFactory(new PropertyValueFactory<>("branch"));

        accountsTable.getColumns().addAll(accNumCol, typeCol, balCol, branchCol);
        accountsTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        vbox.getChildren().addAll(controls, accountsTable);
        return vbox;
    }

    private VBox createOperationsContent() {
        VBox vbox = new VBox(20);
        vbox.setPadding(new Insets(20));
        vbox.setAlignment(Pos.TOP_CENTER);

        Label header = new Label("Perform Transaction");
        header.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setAlignment(Pos.CENTER);

        Label accLabel = new Label("Select Account:");
        ComboBox<Long> accountSelector = new ComboBox<>();
        // Populate this in refreshData
        
        Label typeLabel = new Label("Transaction Type:");
        ComboBox<String> typeSelector = new ComboBox<>();
        typeSelector.getItems().addAll("DEPOSIT", "WITHDRAWAL");
        typeSelector.setValue("DEPOSIT");

        Label amountLabel = new Label("Amount (BWP):");
        TextField amountField = new TextField();
        
        Button submitBtn = new Button("Submit Transaction");
        submitBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        
        grid.add(accLabel, 0, 0);
        grid.add(accountSelector, 1, 0);
        grid.add(typeLabel, 0, 1);
        grid.add(typeSelector, 1, 1);
        grid.add(amountLabel, 0, 2);
        grid.add(amountField, 1, 2);
        grid.add(submitBtn, 1, 3);

        submitBtn.setOnAction(e -> {
            try {
                Long accId = accountSelector.getValue();
                String type = typeSelector.getValue();
                BigDecimal amount = new BigDecimal(amountField.getText());
                
                if (accId == null) throw new Exception("Please select an account");
                
                if (type.equals("DEPOSIT")) {
                    accountController.deposit(accId, amount, "Counter Deposit");
                    showAlert(Alert.AlertType.INFORMATION, "Success", "Deposit Successful!");
                } else {
                    accountController.withdraw(accId, amount, "Counter Withdrawal");
                    showAlert(Alert.AlertType.INFORMATION, "Success", "Withdrawal Successful!");
                }
                refreshData();
                amountField.clear();
            } catch (Exception ex) {
                showAlert(Alert.AlertType.ERROR, "Transaction Failed", ex.getMessage());
            }
        });

        vbox.getChildren().addAll(header, grid);
        
        // Hook up account selector population
        accountsTable.itemsProperty().addListener((obs, oldItems, newItems) -> {
            accountSelector.getItems().clear();
            if (newItems != null) {
                for (Account a : newItems) {
                    accountSelector.getItems().add(a.getId());
                }
            }
        });

        return vbox;
    }
    
    private void showOpenAccountDialog() {
        Dialog<Account> dialog = new Dialog<>();
        dialog.setTitle("Open New Account");
        dialog.setHeaderText("Select Account Details");
        
        ButtonType openButtonType = new ButtonType("Open", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(openButtonType, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));

        ComboBox<String> typeCombo = new ComboBox<>();
        typeCombo.getItems().addAll("SAVINGS", "INVESTMENT", "CHEQUE");
        typeCombo.setValue("SAVINGS");

        TextField initialDep = new TextField();
        initialDep.setPromptText("Initial Deposit");

        grid.add(new Label("Account Type:"), 0, 0);
        grid.add(typeCombo, 1, 0);
        grid.add(new Label("Initial Deposit:"), 0, 1);
        grid.add(initialDep, 1, 1);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == openButtonType) {
                try {
                    BigDecimal amount = new BigDecimal(initialDep.getText());
                    String type = typeCombo.getValue();
                    
                    // Basic Logic to create object based on type
                    long accNum = System.currentTimeMillis(); // Mock generation
                    
                    if (type.equals("SAVINGS")) {
                        return new SavingsAccount(accNum, currentCustomerId, amount, "Main Branch");
                    } else if (type.equals("INVESTMENT")) {
                        return new InvestmentAccount(accNum, currentCustomerId, amount, "Main Branch");
                    } else {
                        return new ChequeAccount(accNum, currentCustomerId, amount, "Main Branch", "Self", "N/A");
                    }
                } catch (Exception e) {
                    showAlert(Alert.AlertType.ERROR, "Error", e.getMessage());
                }
            }
            return null;
        });

        dialog.showAndWait().ifPresent(account -> {
            try {
                accountDAO.createAccount(account);
                refreshData();
                showAlert(Alert.AlertType.INFORMATION, "Success", "Account Opened Successfully");
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    private void refreshData() {
        try {
            List<Account> userAccounts = accountDAO.getAccountsByCustomerId(currentCustomerId);
            accountsTable.setItems(FXCollections.observableArrayList(userAccounts));
            
            BigDecimal total = BigDecimal.ZERO;
            for (Account a : userAccounts) {
                total = total.add(a.getBalance());
                
                // Load transactions for first account for now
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
