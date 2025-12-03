package com.crissystems.busquedaconfuncionhash;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.util.HashMap;

public class Hash1 extends Application {
    @Override
    public void start(Stage stage) {
        HashMap<Integer, String> mapa = new HashMap<>();
        mapa.put(1, "Christian");
        mapa.put(2, "Ing mingo");
        mapa.put(3, "Amilquitar");

        TextField txt = new TextField();
        Button btn = new Button("Buscar");
        Label lbl = new Label();

        btn.setOnAction(e -> {
            int clave = Integer.parseInt(txt.getText());
            String valor = mapa.get(clave);
            lbl.setText(valor != null ? "Valor: " + valor : "Clave no encontrada");
        });

        VBox root = new VBox(10, new Label("Clave:"), txt, btn, lbl);
        stage.setScene(new Scene(root, 300, 200));
        stage.show();
    }

    public static void main(String[] args) { launch(); }
}