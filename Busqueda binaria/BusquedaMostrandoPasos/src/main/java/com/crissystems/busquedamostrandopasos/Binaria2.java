package com.crissystems.busquedamostrandopasos;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Binaria2 extends Application {
    @Override
    public void start(Stage stage) {
        int[] datos = {2, 4, 6, 8, 10, 12, 14};

        TextField txt = new TextField();
        Button btn = new Button("Buscar");
        TextArea area = new TextArea();

        btn.setOnAction(e -> {
            int num = Integer.parseInt(txt.getText());
            int inicio = 0, fin = datos.length - 1;
            area.clear();

            while (inicio <= fin) {
                int mid = (inicio + fin) / 2;
                area.appendText("inicio=" + inicio + ", fin=" + fin + ", mid=" + mid + "\n");

                if (datos[mid] == num) {
                    area.appendText("Encontrado en índice " + mid);
                    return;
                } else if (num < datos[mid]) {
                    fin = mid - 1;
                } else {
                    inicio = mid + 1;
                }
            }
            area.appendText("No encontrado");
        });

        VBox root = new VBox(10, txt, btn, area);
        stage.setScene(new Scene(root, 350, 250));
        stage.show();
    }

    public static void main(String[] args) { launch(); }
}