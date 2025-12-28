module org.example.kankulatorjavafx {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.kankulatorjavafx to javafx.fxml;
    exports org.example.kankulatorjavafx;
}