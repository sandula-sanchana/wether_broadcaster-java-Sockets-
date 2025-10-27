module weather.boardcaster {
    requires javafx.base;
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;

    exports controller;
    opens controller to javafx.fxml;

    exports app;
    opens app to javafx.fxml;
}
