package gui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import util.DatabaseSetup;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Initialize Database Tables
        DatabaseSetup.createTables();
        
        // Load Login FXML
        Parent root = FXMLLoader.load(getClass().getResource("/fxml/login.fxml"));
        
        primaryStage.setTitle("CSE202 Banking System");
        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
