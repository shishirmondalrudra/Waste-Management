module com.example.wastemanagement {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.wastemanagement to javafx.fxml, javafx.base;
    exports com.example.wastemanagement;
}