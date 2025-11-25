package gui;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import dao.CustomerDAO;
import model.Customer;

import java.io.IOException;

public class LoginController {

    @FXML private TextField customerIdField;
    @FXML private TextField passwordField;
    
    private CustomerDAO customerDAO = new CustomerDAO();

    @FXML
    private void handleLogin() {
        try {
            long customerId = Long.parseLong(customerIdField.getText());
            String password = passwordField.getText();

            Customer customer = customerDAO.getCustomerById(customerId);

            if (customer != null && customer.verifyPassword(password)) {
                // Login Success
                loadDashboard(customer);
            } else {
                showAlert("Login Failed", "Invalid Customer ID or Password.");
            }
        } catch (NumberFormatException e) {
            showAlert("Error", "Customer ID must be a number.");
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Error", "Database connection failed.");
        }
    }

    @FXML
    private void handleRegister() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/fxml/register.fxml"));
            Stage stage = (Stage) customerIdField.getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadDashboard(Customer customer) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/dashboard.fxml"));
        Parent root = loader.load();
        
        DashboardController controller = loader.getController();
        controller.initData(customer);
        
        Stage stage = (Stage) customerIdField.getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.centerOnScreen();
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
