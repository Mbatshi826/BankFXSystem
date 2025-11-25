module banking.system {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires javafx.base;
    requires java.sql;

    // Open packages to JavaFX for FXML loading and reflection
    opens gui to javafx.fxml;
    opens controller to javafx.fxml;
    opens model to javafx.base, javafx.fxml;
    opens util to javafx.fxml;
    opens dao to javafx.fxml;

    // Export packages for use by other modules
    exports gui;
    exports controller;
    exports model;
    exports util;
    exports dao;
}
