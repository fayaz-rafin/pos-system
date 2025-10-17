module org.example.possystem {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.possystem to javafx.fxml;
    exports org.example.possystem;
}