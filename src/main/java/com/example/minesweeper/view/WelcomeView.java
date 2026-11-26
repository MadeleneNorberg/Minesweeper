package com.example.minesweeper.view;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class WelcomeView {
    public void showWelcome(Stage mainStage) {
        Stage welcomeStage = new Stage();
        welcomeStage.initOwner(mainStage);
        welcomeStage.initModality(Modality.APPLICATION_MODAL);

        welcomeStage.setTitle("Välkommen");
        welcomeStage.initStyle(StageStyle.UNDECORATED);

        Label welcomeText = new Label("VÄLKOMMEN TILL MINESWEEPER!");

        welcomeText.getStyleClass().add("welcome-text");

        Button startButton = new Button("STARTA SPELET");

        startButton.getStyleClass().add("start-button");

        startButton.setOnAction(event -> welcomeStage.close());

        VBox layout = new VBox(20);
        layout.setAlignment(Pos.CENTER);
        layout.getStyleClass().add("game-background");
        layout.getChildren().addAll(welcomeText, startButton);

        Scene welcomeScene = new Scene(layout, 420, 200);
        welcomeScene.getStylesheets().add(getClass().getResource("/com/example/minesweeper/style.css").toExternalForm());

        welcomeStage.setScene(welcomeScene);
        welcomeStage.showAndWait();
    }
}
