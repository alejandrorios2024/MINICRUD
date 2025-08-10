import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class LoginUI extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("RESTAURANT");

        Label title = new Label("RESTAURANT");
        title.setFont(Font.font("Arial Black", 24));
        title.setTextFill(Color.BLACK);

        Label welcome = new Label("BIENVENIDO");
        welcome.setFont(Font.font("Arial Black", 20));
        welcome.setTextFill(Color.BLACK);

        Label subtitle = new Label("Por favor ingrese sus datos");
        subtitle.setFont(Font.font("Arial", 12));
        subtitle.setTextFill(Color.DARKGRAY);

        TextField emailField = new TextField();
        emailField.setPromptText("Correo Electrónico");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Contraseña");

        CheckBox rememberMe = new CheckBox("Recordarme");
        Hyperlink forgotPassword = new Hyperlink("¿Olvidaste tu contraseña?");
        forgotPassword.setTextFill(Color.GREEN);

        HBox bottomRow = new HBox(10, rememberMe, forgotPassword);
        bottomRow.setAlignment(Pos.CENTER_LEFT);

        // Botón de inicio de sesión
        Button loginButton = new Button("Log In");
        loginButton.setStyle(
                "-fx-background-color: linear-gradient(to right, #1e5821, #2d8b2d);" +
                        " -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 5;"
        );
        loginButton.setPrefWidth(200);

        // Panel de entrada
        VBox loginBox = new VBox(10, welcome, subtitle, emailField, passwordField, bottomRow, loginButton);
        loginBox.setAlignment(Pos.CENTER);
        loginBox.setPadding(new Insets(20));
        loginBox.setStyle(
                "-fx-background-color: #dddddd; -fx-background-radius: 10;" +
                        " -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 10, 0.5, 4, 4);"
        );

        VBox root = new VBox(20, title, loginBox);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f0f0f0;");
        root.setPadding(new Insets(50));

        Scene scene = new Scene(root, 400, 500);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
