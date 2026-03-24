module com.app.jimldirector {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.app.jimldirector to javafx.fxml;
    exports com.app.jimldirector;
}