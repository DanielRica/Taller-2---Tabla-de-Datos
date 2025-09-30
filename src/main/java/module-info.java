module com.example.ejerciciodatos {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.ejerciciodatos to javafx.fxml;
    opens model to javafx.base;
    exports com.example.ejerciciodatos;
}