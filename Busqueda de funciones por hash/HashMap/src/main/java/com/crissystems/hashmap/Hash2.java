package com.crissystems.hashmap;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.util.HashMap;

public class Hash2 extends Application {

    @Override
    public void start(Stage stage) {

        HashMap<String, Integer> mapa = new HashMap<>();
        mapa.put("A", 100);
        mapa.put("B", 200);
        mapa.put("C", 300);

        TextField txt = new TextField();
        Button btn = new Button("Buscar");
        TextArea area = new TextArea();

        btn.setOnAction(e -> {
            String clave = txt.getText();
            area.clear();

            mapa.forEach((k, v) -> area.appendText("Clave=" + k + ", Valor=" + v + "\n"));

            if (mapa.containsKey(clave))
                area.appendText("\nEncontrado: " + mapa.get(clave));
            else
                area.appendText("\nNo encontrado");
        });

        VBox root = new VBox(10, txt, btn, area);
        stage.setScene(new Scene(root, 350, 300));
        stage.show();
    }

    public static void main(String[] args) { launch(); }
}