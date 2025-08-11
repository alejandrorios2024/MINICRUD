import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        VBox panel = new VBox();
        panel.setSpacing(10);
        Button button = new Button("Click Me");
        panel.getChildren().add(button);
        primaryStage.setTitle("hola javafx");

        Scene escena = new Scene(panel, 300, 200);
        primaryStage.setScene(escena);
        primaryStage.show();

    }

    public static void main(String[] args) {
        launch(args);

    }
}