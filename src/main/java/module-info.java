module org.example.studentrecordsystem {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens org.example.studentrecordsystem to javafx.fxml;
    exports org.example.studentrecordsystem;
}