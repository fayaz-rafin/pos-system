module org.example.possystem {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.example.possystem;


    opens org.example.possystem to javafx.fxml;
    exports org.example.possystem;
}