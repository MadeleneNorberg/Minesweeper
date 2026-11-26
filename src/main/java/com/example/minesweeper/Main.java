package com.example.minesweeper;

import com.example.minesweeper.view.Gameview;
import com.example.minesweeper.view.WelcomeView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        stage.setTitle("Minesweeper");

        Gameview gameView = new Gameview();
        WelcomeView welcomeView = new WelcomeView();
        Scene scene = new Scene(gameView.createView(), 800, 580);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());

        stage.setScene(scene);
        stage.show();
        welcomeView.showWelcome(stage);
    }

    public static void main(String[] args) {
        launch(args);
    }


}
