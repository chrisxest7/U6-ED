package com.crissystems.busquedasecuencial;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Secuencial1 extends Application {

    @Override
    public void start(Stage stage) {
        int[] datos = {5, 8, 12, 3, 9, 1};

        TextField txtBuscar = new TextField();
        Button btnBuscar = new Button("Buscar");
        Label resultado = new Label();
        btnBuscar.setOnAction(e -> {
            int num = Integer.parseInt(txtBuscar.getText());
            boolean encontrado = false;

            for (int i = 0; i < datos.length; i++) {
                if (datos[i] == num) {
                    resultado.setText("Encontrado en posición: " + i);
                    encontrado = true;
                    break;
                }
            }

            if (!encontrado) resultado.setText("No encontrado");
        });

        VBox root = new VBox(10, new Label("Número a buscar:"), txtBuscar, btnBuscar, resultado);
        stage.setScene(new Scene(root, 300, 180));
        stage.setTitle("Búsqueda Secuencial 1");
        stage.show();
    }

    public static void main(String[] args) { launch(); }
}
