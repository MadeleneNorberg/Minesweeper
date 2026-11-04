package com.example.minesweeper;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        stage.setTitle("Minesweeper");
        GridPane board = new GridPane();
        Scene scene = new Scene(board ,600,600);
        stage.setScene(scene);
        stage.show();


    }
}
