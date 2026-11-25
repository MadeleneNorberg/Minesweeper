package com.example.minesweeper;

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

        welcomeText.setStyle(
                "-fx-text-fill: #00DFFF;" +
                        "-fx-font-size: 22px;" +
                        "-fx-font-weight: bold;"
        );

        Button startButton = new Button("STARTA SPELET");

        startButton.setStyle(
                "-fx-background-color: #00A8B5;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 10;"
        );

        startButton.setOnAction(event -> welcomeStage.close());

        VBox layout = new VBox(20);
        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-background-color: #0B1220;");
        layout.getChildren().addAll(welcomeText, startButton);

        Scene welcomeScene = new Scene(layout, 420, 200);

        welcomeStage.setScene(welcomeScene);
        welcomeStage.showAndWait();
    }
}
