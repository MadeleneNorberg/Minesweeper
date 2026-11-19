package com.example.minesweeper;

import Minesweeper.Board;
import Minesweeper.Square;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextInputDialog;
import javafx.scene.effect.DropShadow;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Gameview {

    private List<Highscore> score = new ArrayList<>();

    private Board gameboard = new Board();
    private Button[][] buttons = new Button[9][9];
    private boolean gameOver = false;
    private int flagsPlaced = 0;
    private Label mineCounter = new Label("Minor kvar: 10");
    private long startTime;
    private long elapsedTime;
    private boolean timerStarted = false;
    private Label timeLabel = new Label("Tid: 0s");
    private Timeline timer;
    private VBox highScore;
    private Label highscoreLabel = new Label("Inga resultat ännu");
    Label highscoreTitle = new Label ("HIGHSCORE:");

    public HBox createview() {
        setupTimer();
        GridPane board = new GridPane();
        board.setAlignment(Pos.CENTER);
        board.setStyle("-fx-background-color: #0B1220;");
        board.setHgap(4);
        board.setVgap(4);




        Label title = new Label("MINESWEEPER");

        title.setStyle(
                "-fx-text-fill: #00DFFF;" +
                        "-fx-font-size: 22px;" +
                        "-fx-font-weight: bold;"
        );
        title.setMaxWidth(Double.MAX_VALUE);
        title.setAlignment(Pos.CENTER);

        VBox root = new VBox();
        root.setSpacing(8);
        root.setPadding(new Insets(15));
        mineCounter.setStyle(
                "-fx-text-fill: #00DFFF;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-padding: 4;"
        );
        root.setStyle("-fx-background-color: #0B1220;");
        root.getChildren().addAll(title, mineCounter,timeLabel, board);


        HBox mainLayout =new HBox(30);
        mainLayout.setAlignment(Pos.CENTER);
        mainLayout.setStyle("-fx-background-color: #0B1220");
        mainLayout.getChildren().add(root);

        highScore = new VBox(10);
        highScore.setPadding(new Insets(15));

        timeLabel.setStyle(
                "-fx-text-fill: white;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;"
        );
        highscoreLabel.setStyle(
                "-fx-text-fill: white;" +
                        "-fx-font-size: 16px;"
        );
    highScore.setStyle(
                "-fx-background-color: #16213B;" +
                        "-fx-background-radius: 12;"
        );

        highscoreTitle.setStyle(
                "-fx-text-fill: #00DFFF;" +
                        "-fx-font-size: 20px;" +
                        "-fx-font-weight: bold;"
        );
        highScore.getChildren().addAll(highscoreTitle,highscoreLabel);
        mainLayout.getChildren().add(highScore);
        loadHighscores();


        for (int i = 0; i < 9; i++) {

            for (int j = 0; j < 9; j++) {
                Button button = new Button();
                buttons[i][j] = button;
                button.setPrefHeight(48);
                button.setPrefWidth(48);

                button.setMinSize(48, 48);
                button.setMaxSize(48, 48);
                styleHiddenButton(button);
                board.add(button, j, i);


                final int row = i;
                final int column = j;
                button.setOnAction(event -> {
                    if (gameOver) {
                        return;
                    }
                        if(!timerStarted){
                            startTime = System.currentTimeMillis();
                            timerStarted = true;
                            timer.play();
                        }

                    Square clickedSquare = gameboard.getSquare(row, column);
                    gameboard.revealSquare(row, column);
                    updateBoard();

                    if (clickedSquare.hasMine() && clickedSquare.isOpened()) {
                        gameOver = true;
                        revealAllMines();
                        showGameOver();
                    } else if (gameboard.hasWon()) {
                        gameOver = true;
                        showWin();

                    }
                });
                button.setOnMouseClicked(event -> {
                    if (gameOver) {
                        return;
                    }
                    Square clickedSquare = gameboard.getSquare(row, column);

                    if (event.getButton() == MouseButton.SECONDARY) {
                        if (!clickedSquare.isOpened()) {

                            if (flagsPlaced < 10 || clickedSquare.isFlagged()) {


                                clickedSquare.setFlagged(!clickedSquare.isFlagged());
                                if (clickedSquare.isFlagged()) {
                                    flagsPlaced++;
                                    button.setText("🚩");
                                    button.setStyle(
                                            "-fx-background-color: #16213B;" +
                                                    "-fx-text-fill: #00E5FF;" +
                                                    "-fx-font-size: 18px;" +
                                                    "-fx-background-radius: 12;" +
                                                    "-fx-border-color: #00A8B5;" +
                                                    "-fx-border-width: 1;" +
                                                    "-fx-border-radius: 12;"
                                    );
                                } else {
                                    flagsPlaced--;
                                    button.setText("");
                                    styleHiddenButton(button);
                                }
                                mineCounter.setText("Minor kvar: " + (10 - flagsPlaced));
                            }

                        }
                    }
                });



            }

        }
        return mainLayout;

    }

    private void updateBoard() {

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {

                Square square = gameboard.getSquare(i, j);

                if (square.isOpened()) {
                    buttons[i][j].setStyle(
                            "-fx-background-color: #DCEEFF;" +
                                    "-fx-text-fill: #1E293B;" +
                                    "-fx-font-size: 18px;" +
                                    "-fx-font-weight: bold;" +
                                    "-fx-background-radius: 5;"
                    );
                    if (square.hasMine()) {
                        buttons[i][j].setText("💣");

                    } else {
                        int number = square.getNearbyMines();
                        if (number == 0) {
                            buttons[i][j].setText("");
                        } else {
                            buttons[i][j].setText(String.valueOf(number));
                        }


                        String color = switch (number) {
                            case 1 -> "#00DFFF";
                            case 2 -> "#7CFF41";
                            case 3 -> "#FF9F2D";
                            case 4 -> "#FFF200";
                            case 5 -> "#FF4560";
                            case 6 -> "#B66DFF";
                            default -> "#FFFFFF";
                        };

                        DropShadow glow = new DropShadow();
                        glow.setColor(Color.web(color, 0.4));
                        glow.setRadius(6);
                        glow.setSpread(0.1);

                        buttons[i][j].setEffect(glow);

                        buttons[i][j].setStyle(
                                "-fx-background-color: #304466;"  +
                                        "-fx-text-fill: " + color + ";" +
                                        "-fx-font-size: 22px;" +
                                        "-fx-font-weight: bold;" +
                                        "-fx-background-radius: 12;"
                        );
                    }

                }
            }
        }
    }
    private long getelapsedTime (){
        return (System.currentTimeMillis() - startTime) /1000;

    }
    private void setupTimer(){
            timer = new Timeline(
                    new KeyFrame(Duration.seconds(1), event -> {
                        timeLabel.setText("Tid: " + getelapsedTime() + " s");
                    })
            );

            timer.setCycleCount(Timeline.INDEFINITE);
        }
    private void updateHighscore() {
        StringBuilder text = new StringBuilder();
        for (Highscore result : score){
            String name = result.getPlayerName();
            long time = result.getTime();

            text.append(name);
            text.append(" - ");
            text.append(time);
            text.append(" s");
            text.append("\n");
        }
        highscoreLabel.setText(text.toString());

    }
    private void saveHighscores() {

            try {
                FileWriter writer = new FileWriter("highscores.txt");
                for (Highscore result : score) {
                    writer.write(result.getPlayerName());
                    writer.write(";");
                    writer.write(String.valueOf(result.getTime()));
                    writer.write("\n");

                }
                writer.close();
            } catch (IOException e) {
                System.out.println("Kunde inte spara highscore!");
            }

        }
    private void loadHighscores() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("highscores.txt"));
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");
                String name = parts[0];
                long time = Long.parseLong(parts[1]);
                Highscore result = new Highscore(name, time);
                score.add(result);
            }
            reader.close();
            score.sort(Comparator.comparingLong(Highscore::getTime));
            updateHighscore();
        } catch (IOException e) {
            System.out.println("Kunde inte läsa highscore!");
        } catch (NumberFormatException e) {
            System.out.println("Felaktigt format i highscore-filen!");
        }
    }


    private void revealAllMines() {
        for(int i = 0; i < 9; i++){
            for(int j = 0; j < 9; j++ ){
                Square square = gameboard.getSquare(i, j);
                if (square.hasMine()) {
                    buttons[i][j].setText("💣");

                }
            }
        }

    }


    private void showGameOver(){
        timer.stop();
        highScore.getChildren().clear();
        Button playAgainButton = new Button("Spela igen");
        playAgainButton.setStyle(
                "-fx-background-color: #00DFFF;" +
                        "-fx-text-fill: #101827;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8px;" +
                        "-fx-padding: 10px 20px;"
        );


        Label gameOverLabel = new Label("GAME OVER!");
        gameOverLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #d32f2f;");



        highScore.getChildren().addAll(gameOverLabel, playAgainButton);

        playAgainButton.setOnAction(event -> {
            restartGame();
            highScore.getChildren().clear();
            highScore.getChildren().addAll(highscoreTitle, highscoreLabel);

        });




    }
    private void showWin(){
        timer.stop();
        elapsedTime = getelapsedTime();
        


        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Highscore");
        dialog.setHeaderText("Grattis! Du vann!");
        dialog.setContentText("Ange ditt namn:");


        Optional<String> playerName = dialog.showAndWait();
        if (playerName.isPresent()) {
            String name = playerName.get();


            Highscore result = new Highscore(name, elapsedTime);
            score.add(result);
            score.sort(Comparator.comparingLong(Highscore::getTime));
            updateHighscore();
            saveHighscores();
        }
        highScore.getChildren().clear();



        Button playAgainButton = new Button("Spela igen");

        Label winLabel = new Label(" YOU WIN!");
        winLabel.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-text-fill: green;");
        highScore.getChildren().addAll(winLabel, playAgainButton);


        playAgainButton.setOnAction(event -> {
            restartGame();
            highScore.getChildren().clear();
            highScore.getChildren().addAll(highscoreTitle, highscoreLabel);
        });



    }
    private void restartGame(){
        gameboard = new Board();
        gameOver = false;

        timerStarted = false;
        elapsedTime = 0;
        timeLabel.setText("Tid: 0 s");

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                buttons[i][j].setText("");
                styleHiddenButton(buttons[i][j]);

            }
        }

        flagsPlaced = 0;
        mineCounter.setText("Minor kvar: " + (10 - flagsPlaced));
    }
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


    private void styleHiddenButton(Button button) {

        button.setStyle(
                "-fx-background-color: #16213B;" +
                        "-fx-text-fill: #00E5FF;" +
                        "-fx-font-size: 20px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 12;" +
                        "-fx-border-color: #00A8B5;" +
                        "-fx-border-width: 1;" +
                        "-fx-border-radius: 12;"
        );

        DropShadow neonGlow = new DropShadow();
        neonGlow.setColor(Color.web("#00E5FF", 0.35));
        neonGlow.setRadius(5);
        neonGlow.setSpread(0.1);

        button.setEffect(neonGlow);
    }



}

