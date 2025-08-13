module org.example.gymforlayered {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires static lombok;
    requires java.mail;


    opens org.example.gymforlayered to javafx.fxml;
    exports org.example.gymforlayered;
}