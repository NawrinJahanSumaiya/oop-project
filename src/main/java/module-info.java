module com.example.banijjomela1 {
    requires javafx.controls;
    requires javafx.fxml;

    exports com.example.banijjomela1;
    exports controller;
    exports model;

    opens com.example.banijjomela1 to javafx.fxml;
    opens com.example.banijjomela1.id2310153.home to javafx.fxml;
    opens com.example.banijjomela1.id2310153.visitor.controller to javafx.fxml;
    opens com.example.banijjomela1.id2310153.ticketingofficer.controller to javafx.fxml;

    opens controller to javafx.fxml;
    opens model to javafx.base;
}
