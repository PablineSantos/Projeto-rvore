module com.example.trabalhoarvoresv {
    requires javafx.controls;
    requires javafx.fxml;



    opens com.example.trabalhoarvoresv to javafx.fxml;
    exports com.example.trabalhoarvoresv;
}