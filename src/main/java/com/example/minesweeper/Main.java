package com.example.minesweeper;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

    public class Main extends Application {

        @Override
        public void start(Stage stage) {
            stage.setTitle("Minesweeper");

            Gameview gameView = new Gameview();
            WelcomeView welcomeView = new WelcomeView();
            Scene scene = new Scene(gameView.createview(), 800, 580);

            stage.setScene(scene);
            stage.show();
            welcomeView.showWelcome(stage);
        }

        public static void main(String[] args) {
            launch(args);
        }
    }
