module com.example.oopmale {
    requires javafx.controls;
    requires javafx.fxml;

    requires java.rmi;
    requires java.desktop;

    opens com.example.oopmale to javafx.fxml;
    exports com.example.oopmale;
}