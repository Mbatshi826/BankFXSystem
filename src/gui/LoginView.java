package gui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import util.DatabaseSetup;

public class LoginView extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Initialize Database Tables on startup
        try {
            DatabaseSetup.createTables();
        } catch (Exception e) {
            e.printStackTrace();
            showError("Database Error", "Failed to initialize database: " + e.getMessage());
            return;
        }

        primaryStage.setTitle("CSE202 Bank - Login");

        GridPane grid = new GridPane();
        grid.setAlignment(javafx.geometry.Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(25, 25, 25, 25));

        Label titleLabel = new Label("CSE202 Banking System");
        titleLabel.setStyle("-fx-font-size: 18; -fx-font-weight: bold;");
        grid.add(titleLabel, 0, 0);
        GridPane.setColumnSpan(titleLabel, 2);

        Label userLabel = new Label("Customer ID:");
        grid.add(userLabel, 0, 1);

        TextField userTextField = new TextField();
        grid.add(userTextField, 1, 1);

        Label pwLabel = new Label("Password:");
        grid.add(pwLabel, 0, 2);

        PasswordField pwBox = new PasswordField();
        grid.add(pwBox, 1, 2);

        Button btnSignIn = new Button("Sign in");
        Button btnRegister = new Button("Register");
        
        HBox hbBtn = new HBox(10);
        hbBtn.setAlignment(javafx.geometry.Pos.BOTTOM_RIGHT);
        hbBtn.getChildren().addAll(btnSignIn, btnRegister);
        grid.add(hbBtn, 1, 4);

        final Label actiontarget = new Label();
        grid.add(actiontarget, 1, 6);

        btnSignIn.setOnAction(e -> {
            String customerId = userTextField.getText().trim();
            String password = pwBox.getText();

            if (customerId.isEmpty() || password.isEmpty()) {
                actiontarget.setText("Please enter both Customer ID and Password");
                actiontarget.setStyle("-fx-text-fill: red;");
            } else {
                // Navigate to Main Banking System
                BankingSystem mainApp = new BankingSystem();
                try {
                    mainApp.start(new Stage());
                    primaryStage.close();
                } catch (Exception ex) {
                    actiontarget.setText("Error launching banking system");
                    actiontarget.setStyle("-fx-text-fill: red;");
                    ex.printStackTrace();
                }
            }
        });

        btnRegister.setOnAction(e -> {
            RegisterView registerView = new RegisterView();
            try {
                registerView.start(new Stage());
                primaryStage.close();
            } catch (Exception ex) {
                actiontarget.setText("Error launching registration");
                actiontarget.setStyle("-fx-text-fill: red;");
                ex.printStackTrace();
            }
        });

        Scene scene = new Scene(grid, 400, 350);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
