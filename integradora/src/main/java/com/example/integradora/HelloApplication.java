package com.example.integradora; // Ajusta este paquete según tu estructura de proyecto

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
            Scene scene = new Scene(fxmlLoader.load(), 800, 600);

            primaryStage.setTitle("Mi Aplicación JavaFX"); // Puedes cambiar el título de la ventana
            primaryStage.setScene(scene);
            primaryStage.show();

        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Error al cargar la vista FXML: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        launch();
    }
}