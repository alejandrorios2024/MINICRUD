package com.example.integradora;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloController {

    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private Label errorLabel;

    @FXML
    private void handleLogin(ActionEvent event) { // Asegúrate de que tenga ActionEvent event
        String username = usernameField.getText();
        String password = passwordField.getText();

        if ("Yazveck".equals(username) && "contrasena".equals(password)) {
            errorLabel.setVisible(false);
            System.out.println("¡Bienvenido, Yazveck!");

            // --- Lógica para cambiar a la nueva ventana (loading-view.fxml) ---
            try {
                // Obtiene el Stage (ventana) actual desde el evento
                Stage currentStage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();

                FXMLLoader loader = new FXMLLoader(getClass().getResource("/loading-view.fxml"));
                Parent root = loader.load();

                // Crea una nueva escena con el contenido cargado
                Scene newScene = new Scene(root);

                // Establece la nueva escena en el Stage actual
                currentStage.setScene(newScene);
                currentStage.setTitle("Iniciando Sesión..."); // Cambia el título de la ventana
                currentStage.show(); // Muestra la ventana con la nueva escena

            } catch (IOException e) {
                // Maneja cualquier error que ocurra al cargar el FXML
                e.printStackTrace();
                System.err.println("Error al cargar la pantalla de carga: " + e.getMessage());
                errorLabel.setText("Error interno: No se pudo cargar la siguiente pantalla.");
                errorLabel.setVisible(true);
            }

        } else {
            errorLabel.setText("Credenciales incorrectas");
            errorLabel.setVisible(true);
        }
    }
}