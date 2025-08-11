package com.example.botonesespecial;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;

public class HelloController {
    @FXML
    private Label lblResultado;

    @FXML
    private TextField txt1;

    @FXML
    private TextField txt2;

    @FXML
    protected void onSumarClick() {
        try {
            double num1 = Double.parseDouble(txt1.getText());
            double num2 = Double.parseDouble(txt2.getText());
            double resultado = num1 + num2;
            lblResultado.setText("Resultado: " + resultado);
        } catch (NumberFormatException e) {
            lblResultado.setText("Ingresa numeros validos.");
        }
    }

    @FXML
    protected void onRestarClick() {
        try {
            double num1 = Double.parseDouble(txt1.getText());
            double num2 = Double.parseDouble(txt2.getText());
            double resultado = num1 - num2;
            lblResultado.setText("Resultado: " + resultado);
        } catch (NumberFormatException e) {
            lblResultado.setText("Ingresa numeros validos.");
        }
    }

    @FXML
    protected void onMultiplicarClick() {
        try {
            double num1 = Double.parseDouble(txt1.getText());
            double num2 = Double.parseDouble(txt2.getText());
            double resultado = num1 * num2;
            lblResultado.setText("Resultado: " + resultado);
        } catch (NumberFormatException e) {
            lblResultado.setText("Ingresa numeros validos.");
        }
    }

    @FXML
    protected void onDividirClick() {
        try {
            double num1 = Double.parseDouble(txt1.getText());
            double num2 = Double.parseDouble(txt2.getText());
            if (num2 == 0) {
                lblResultado.setText("No se puede dividir entre cero.");
            } else {
                double resultado = num1 / num2;
                lblResultado.setText("Resultado: " + resultado);
            }
        } catch (NumberFormatException e) {
            lblResultado.setText("Ingresa numeros validos.");
        }
    }
}
