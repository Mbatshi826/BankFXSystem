package gui;

import dao.CustomerDAO;
import model.Customer;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class RegisterView extends Application {

    private CustomerDAO customerDAO = new CustomerDAO();

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("CSE202 Bank - Register");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(25));

        TextField firstName = new TextField();
        firstName.setPromptText("First Name");
        
        TextField lastName = new TextField();
        lastName.setPromptText("Last Name");
        
        TextField address = new TextField();
        address.setPromptText("Address");
        
        PasswordField password = new PasswordField();
        password.setPromptText("Password");

        Button btnRegister = new Button("Register");
        
        grid.add(new Label("First Name:"), 0, 0);
        grid.add(firstName, 1, 0);
        grid.add(new Label("Last Name:"), 0, 1);
        grid.add(lastName, 1, 1);
        grid.add(new Label("Address:"), 0, 2);
        grid.add(address, 1, 2);
        grid.add(new Label("Password:"), 0, 3);
        grid.add(password, 1, 3);
        grid.add(btnRegister, 1, 4);

        btnRegister.setOnAction(e -> {
            try {
                Customer newCustomer = new Customer(
                    firstName.getText(),
                    lastName.getText(),
                    address.getText(),
                    password.getText()
                );
                customerDAO.addCustomer(newCustomer);
                
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Success");
                alert.setContentText("Registration Successful! Please Login.");
                alert.showAndWait();
                
                new LoginView().start(new Stage());
                primaryStage.close();
                
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        Scene scene = new Scene(grid, 350, 300);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
