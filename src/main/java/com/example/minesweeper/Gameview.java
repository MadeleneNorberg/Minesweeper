package com.example.minesweeper;

import Minesweeper.Board;
import Minesweeper.Square;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextInputDialog;
import javafx.scene.effect.DropShadow;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import java.util.Optional;

public class Gameview {

    private HighscoreManager highscoreManager = new HighscoreManager();
    private GameTimer gameTimer = new GameTimer();
    private Board gameboard = new Board();
    private Button[][] buttons = new Button[9][9];
    private boolean gameOver = false;
    private int flagsPlaced = 0;
    private Label mineCounter = new Label("Minor kvar: 10");

    private Label timeLabel = new Label("Tid: 0s");

    private VBox highScore;
    private Label highscoreLabel = new Label("Inga resultat ännu");
    Label highscoreTitle = new Label("HIGHSCORE:");

    public HBox createView() {
        gameTimer.setupTimer(timeLabel);
        GridPane board = createBoard();
        Label title = createTitle();

        VBox root = new VBox();
        root.setSpacing(8);
        root.setPadding(new Insets(15));
        mineCounter.getStyleClass().add("mine-counter");
        root.getStyleClass().add("game-background");
        root.getChildren().addAll(title, mineCounter, timeLabel, board);


        HBox mainLayout = new HBox(30);
        mainLayout.setAlignment(Pos.CENTER);
        mainLayout.getStyleClass().add("game-background");
        mainLayout.getChildren().add(root);


        timeLabel.getStyleClass().add("time-label");
        highScore = createHighscorePanel();
        mainLayout.getChildren().add(highScore);
        highscoreManager.loadHighscores();
        updateHighscore();

        createButtons(board);

        return mainLayout;

    }

    private void updateBoard() {

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {

                Square square = gameboard.getSquare(i, j);

                if (square.isOpened()) {
                    buttons[i][j].setStyle("");

                    if (square.hasMine()) {
                        setButtonStyle(buttons[i][j], "mine-button");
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

                        buttons[i][j].setStyle("-fx-text-fill: " + color);
                        setButtonStyle(buttons[i][j], "opened-button");
                    }


                }
            }
        }
    }


    private void updateHighscore() {
        StringBuilder text = new StringBuilder();
        for (Highscore result : highscoreManager.getScore()) {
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

    private void revealAllMines() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                Square square = gameboard.getSquare(i, j);
                if (square.hasMine()) {
                    buttons[i][j].setText("💣");

                }
            }
        }

    }


    private void showGameOver() {
        gameTimer.stop();
        highScore.getChildren().clear();
        Button playAgainButton = new Button("Spela igen");
        playAgainButton.getStyleClass().add("play-again-button");

        Label gameOverLabel = new Label("GAME OVER!");
        gameOverLabel.getStyleClass().add("game-over-label");


        highScore.getChildren().addAll(gameOverLabel, playAgainButton);

        playAgainButton.setOnAction(event -> {
            restartGame();
            highScore.getChildren().clear();
            highScore.getChildren().addAll(highscoreTitle, highscoreLabel);

        });


    }

    private void showWin() {
        gameTimer.stop();
        long elapsedTime = gameTimer.getElapsedTime();


        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Highscore");
        dialog.setHeaderText("Grattis! Du vann!");
        dialog.setContentText("Ange ditt namn:");


        Optional<String> playerName = dialog.showAndWait();
        if (playerName.isPresent()) {
            String name = playerName.get();


            Highscore result = new Highscore(name, elapsedTime);
            highscoreManager.addScore(result);

            updateHighscore();
            highscoreManager.saveHighscores();
        }
        highScore.getChildren().clear();


        Button playAgainButton = new Button("Spela igen");
        playAgainButton.getStyleClass().add("play-again-button");

        Label winLabel = new Label(" YOU WIN!");
        winLabel.getStyleClass().add("win-label");
        highScore.getChildren().addAll(winLabel, playAgainButton);


        playAgainButton.setOnAction(event -> {
            restartGame();
            highScore.getChildren().clear();
            highScore.getChildren().addAll(highscoreTitle, highscoreLabel);
        });


    }

    private void restartGame() {
        gameboard = new Board();
        gameOver = false;

        gameTimer.reset();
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


    private void styleHiddenButton(Button button) {
        button.setStyle("");
        setButtonStyle(button, "hidden-button");
    }

    private void setButtonStyle(Button button, String styleClass) {
        button.getStyleClass().remove("opened-button");
        button.getStyleClass().remove("mine-button");
        button.getStyleClass().remove("flagged-button");
        button.getStyleClass().remove("hidden-button");
        button.getStyleClass().add(styleClass);

    }

    private GridPane createBoard() {
        GridPane board = new GridPane();
        board.setAlignment(Pos.CENTER);
        board.getStyleClass().add("game-background");
        board.setHgap(4);
        board.setVgap(4);

        return board;
    }

    private Label createTitle() {
        Label title = new Label("MINESWEEPER");
        title.getStyleClass().add("game-title");
        title.setMaxWidth(Double.MAX_VALUE);
        title.setAlignment(Pos.CENTER);

        return title;
    }

    private VBox createHighscorePanel() {
        highScore = new VBox(10);
        highScore.setPadding(new Insets(15));
        highscoreLabel.getStyleClass().add("highscore-label");

        highScore.getStyleClass().add("highscore-panel");

        highscoreTitle.getStyleClass().add("highscore-title");

        highScore.getChildren().addAll(highscoreTitle, highscoreLabel);

        return highScore;

    }

    private void createButtons(GridPane board) {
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
                    handleLeftClick(row, column);

                });
                button.setOnMouseClicked(event -> {
                    if (event.getButton() == MouseButton.SECONDARY) {
                        handleRightClick(row, column, button);

                    }
                });


            }

        }


    }

    private void handleLeftClick(int row, int column) {
        if (gameOver) {
            return;
        }
        gameTimer.start();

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


    }

    private void handleRightClick(int row, int column, Button button) {
        if (gameOver) {
            return;
        }
        Square clickedSquare = gameboard.getSquare(row, column);
        if (!clickedSquare.isOpened()) {

            if (flagsPlaced < 10 || clickedSquare.isFlagged()) {


                clickedSquare.setFlagged(!clickedSquare.isFlagged());
                if (clickedSquare.isFlagged()) {
                    flagsPlaced++;
                    button.setText("🚩");

                    button.getStyleClass().remove("hidden-button");
                    setButtonStyle(button, "flagged-button");

                } else {
                    flagsPlaced--;
                    button.setText("");
                    styleHiddenButton(button);
                }
                mineCounter.setText("Minor kvar: " + (10 - flagsPlaced));
            }
        }
    }
}

