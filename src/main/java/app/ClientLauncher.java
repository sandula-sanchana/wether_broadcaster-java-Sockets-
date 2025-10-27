package app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class ClientLauncher extends Application {
    @Override
    public void start(Stage stage) throws Exception {
      Scene scene = new Scene(FXMLLoader.load(getClass().getResource("/view/ClientUI.fxml")));
      stage.setScene(scene);
      stage.setTitle("Client");
      stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
