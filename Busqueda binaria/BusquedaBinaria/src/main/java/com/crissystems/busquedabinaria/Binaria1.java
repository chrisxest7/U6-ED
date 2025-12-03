package com.crissystems.busquedabinaria;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.util.Arrays;

public class Binaria1 extends Application {
    @Override
    public void start(Stage stage) {
        int[] datos = {3, 5, 8, 12, 15, 20};

        TextField txt = new TextField();
        Button btn = new Button("Buscar");
        Label lbl = new Label();

        btn.setOnAction(e -> {
            int num = Integer.parseInt(txt.getText());
            int inicio = 0, fin = datos.length - 1;

            while (inicio <= fin) {
                int mid = (inicio + fin) / 2;

                if (datos[mid] == num) {
                    lbl.setText("Encontrado en índice: " + mid);
                    return;
                } else if (num < datos[mid]) {
                    fin = mid - 1;
                } else {
                    inicio = mid + 1;
                }
            }
            lbl.setText("No encontrado");
        });

        VBox root = new VBox(10, txt, btn, lbl);
        stage.setScene(new Scene(root, 300, 150));
        stage.show();
    }

    public static void main(String[] args) { launch(); }
}