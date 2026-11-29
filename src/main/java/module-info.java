module com.example.banijjomela1 {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.banijjomela1 to javafx.fxml;
    opens controller to javafx.fxml;
    opens model to javafx.base;

    exports com.example.banijjomela1;
    exports controller;
    exports model;
}