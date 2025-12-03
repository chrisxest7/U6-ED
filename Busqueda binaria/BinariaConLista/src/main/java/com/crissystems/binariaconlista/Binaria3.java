package com.crissystems.binariaconlista;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.util.Arrays;

public class Binaria3 extends Application {

    @Override
    public void start(Stage stage) {

        TextField txtLista = new TextField();
        TextField txtBuscar = new TextField();
        Button btn = new Button("Buscar");
        Label lbl = new Label();

        btn.setOnAction(e -> {
            String[] partes = txtLista.getText().split(",");
            int[] datos = Arrays.stream(partes).mapToInt(s -> Integer.parseInt(s.trim())).toArray();
            Arrays.sort(datos);

            int num = Integer.parseInt(txtBuscar.getText());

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

        VBox root = new VBox(10,
                new Label("Lista (ej: 4,1,7,3):"), txtLista,
                new Label("Número a buscar:"), txtBuscar,
                btn, lbl);

        stage.setScene(new Scene(root, 350, 250));
        stage.show();
    }

    public static void main(String[] args) { launch(); }
}