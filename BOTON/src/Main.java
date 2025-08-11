import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        VBox panel = new VBox();
        panel.setSpacing(10);

 
        Button botonNombre = new Button("Nombre");
        botonNombre.setOnAction(e -> {
            Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Nombre");
            alerta.setHeaderText(null);
            alerta.setContentText("Alejandro Andersen");
            alerta.showAndWait();
        });


        Button botonGenero = new Button("Género");
        botonGenero.setOnAction(e -> {
            Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Género");
            alerta.setHeaderText(null);
            alerta.setContentText("Masculino");
            alerta.showAndWait();
        });

        // Botón de edad
        Button botonEdad = new Button("Edad");
        botonEdad.setOnAction(e -> {
            Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Edad");
            alerta.setHeaderText(null);
            alerta.setContentText("19");
            alerta.showAndWait();
        });


        panel.getChildren().addAll(botonNombre, botonGenero, botonEdad);

        primaryStage.setTitle("Hola JavaFX!");
        Scene escena = new Scene(panel, 300, 200);
        primaryStage.setScene(escena);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
