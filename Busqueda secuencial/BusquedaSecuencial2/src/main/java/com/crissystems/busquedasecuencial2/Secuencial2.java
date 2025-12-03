package com.crissystems.busquedasecuencial2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Secuencial2 extends Application {
    @Override
    public void start(Stage stage) {
        int[] datos = {10, 20, 30, 40, 50};

        TextField txt = new TextField();
        Button btn = new Button("Buscar");
        TextArea area = new TextArea();

        btn.setOnAction(e -> {
            int num = Integer.parseInt(txt.getText());
            area.clear();

            for (int i = 0; i < datos.length; i++) {
                area.appendText("Revisando: " + datos[i] + "\n");
                if (datos[i] == num) {
                    area.appendText("Encontrado en índice " + i);
                    return;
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