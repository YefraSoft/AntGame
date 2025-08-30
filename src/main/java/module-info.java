module graphics.ant {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.ikonli.javafx;
    requires java.desktop;

    opens graphics.ant to javafx.fxml;
    opens graphics.ant.controllers to javafx.fxml;
    exports graphics.ant;
    exports graphics.ant.controllers;
}