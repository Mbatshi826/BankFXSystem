package gui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.geometry.Insets;

public class BankingSystem extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("CSE202 Banking System");

        // Main Layout
        BorderPane root = new BorderPane();
        
        // Header
        Label headerLabel = new Label("CSE202 Banking System");
        headerLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-padding: 20;");
        root.setTop(headerLabel);

        // Sidebar/Menu
        VBox sidebar = new VBox(10);
        sidebar.setPadding(new Insets(20));
        sidebar.setStyle("-fx-background-color: #f0f0f0;");
        
        Button dashboardBtn = new Button("Dashboard");
        Button accountsBtn = new Button("Accounts");
        Button transactionsBtn = new Button("Transactions");
        
        dashboardBtn.setMaxWidth(Double.MAX_VALUE);
        accountsBtn.setMaxWidth(Double.MAX_VALUE);
        transactionsBtn.setMaxWidth(Double.MAX_VALUE);

        sidebar.getChildren().addAll(dashboardBtn, accountsBtn, transactionsBtn);
        root.setLeft(sidebar);

        // Center Content (Dashboard View)
        VBox content = new VBox(20);
        content.setPadding(new Insets(20));
        
        Label welcomeLabel = new Label("Welcome, Customer");
        welcomeLabel.setStyle("-fx-font-size: 18px;");
        
        Label balanceLabel = new Label("Total Balance: P 67,500.50");
        balanceLabel.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-text-fill: #2563eb;");

        content.getChildren().addAll(welcomeLabel, balanceLabel);
        root.setCenter(content);

        Scene scene = new Scene(root, 1024, 768);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
