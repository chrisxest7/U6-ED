package com.crissystems.hashconfuncionhashsimple;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Hash3 extends Application {

    @Override
    public void start(Stage stage) {

        TextField txt = new TextField();
        Button btn = new Button("Calcular hash");
        Label lbl = new Label();

        btn.setOnAction(e -> {
            String palabra = txt.getText();
            int hash = Math.abs(palabra.hashCode()) % 10;
            lbl.setText("Índice hash: " + hash);
        });

        VBox root = new VBox(10, txt, btn, lbl);
        stage.setScene(new Scene(root, 300, 200));
        stage.show();
    }

    public static void main(String[] args) { launch(); }
}