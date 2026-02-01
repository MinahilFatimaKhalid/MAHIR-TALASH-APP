package frontend;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    private static Stage primary;

    public static Stage getStage() {
        return primary;
    }

    @Override
    public void start(Stage stage) {
        primary = stage;
        stage.setTitle("Mahir Talash");
        stage.setScene(LoginScreen.getScene());
        stage.show();
    }

    public static void setScene(Scene s){
        primary.setScene(s);
    }

    public static void main(String[] args) {
        launch();
    }
}