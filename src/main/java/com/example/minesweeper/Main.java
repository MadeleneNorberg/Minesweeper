package com.example.minesweeper;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.input.MouseButton;
import Minesweeper.Board;
import Minesweeper.Square;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.scene.effect.DropShadow;
import javafx.scene.paint.Color;



public class Main extends Application {
    private Board gameboard = new Board();
    private Button[][] buttons = new Button[9][9];
    private boolean gameOver = false;
    private int flagsPlaced = 0;
    private Label mineCounter = new Label("Minor kvar: 10");

    @Override
    public void start(Stage stage) throws Exception {
        stage.setTitle("Minesweeper");

        GridPane board = new GridPane();
        board.setStyle("-fx-background-color: #0B1220;");
        board.setHgap(4);
        board.setVgap(4);

        VBox root = new VBox();
        root.getChildren().add(mineCounter);
        root.getChildren().add(board);

        Scene scene = new Scene(root, 600, 600);
        stage.setScene(scene);
        stage.show();

        for (int i = 0; i < 9; i++) {

            for (int j = 0; j < 9; j++) {
                Button button = new Button();
                buttons[i][j] = button;

                button.setPrefHeight(50);
                button.setPrefWidth(50);
                button.setStyle(
                        "-fx-background-color: #16213B;" +
                                "-fx-text-fill: #00E5FF;" +
                                "-fx-font-size: 26px;" +
                                "-fx-font-weight: bold;" +
                                "-fx-background-radius: 12;" +
                                "-fx-border-color: #00E5FF;" +
                                "-fx-border-width: 2;" +
                                "-fx-border-radius: 12;"
                );
                DropShadow neonGlow = new DropShadow();

                neonGlow.setColor(Color.web("#00E5FF", 0.4));
                neonGlow.setRadius(6);
                neonGlow.setSpread(0.1);

                button.setEffect(neonGlow);
                board.add(button, j, i);


                Square square = gameboard.getSquare(i, j);
                button.setOnAction(event -> {
                    if(gameOver){
                        return;
                    }
                    Square clickedSquare = gameboard.getSquare(square.getRow(), square.getColumn());
                    gameboard.revealSquare(square.getRow(), square.getColumn());
                    updateBoard();

                    if(clickedSquare.HasMine()&& clickedSquare.isOpened()){
                        gameOver=true;
                        showGameOver();


                    }
                    else if (gameboard.hasWon()) {
                        gameOver = true;
                        showWin();

                    }
                });
                button.setOnMouseClicked(event -> {
                    if(gameOver){
                        return;
                    }
                    Square clickedSquare = gameboard.getSquare(square.getRow(), square.getColumn());

                    if (event.getButton() == MouseButton.SECONDARY) {
                        if (!clickedSquare.isOpened()) {
                            clickedSquare.setFlagged(!clickedSquare.isFlagged());
                            if (clickedSquare.isFlagged()) {
                                flagsPlaced++;
                                button.setText("🚩");
                            } else {
                                flagsPlaced--;
                                button.setText("");
                            }
                            mineCounter.setText("Minor kvar: " + (10 - flagsPlaced));

                        }
                    }
                });
            }


        }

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
                    if (square.HasMine()) {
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
                                "-fx-background-color: #16213B;" +
                                        "-fx-text-fill: " + color + ";" +
                                        "-fx-font-size: 28px;" +
                                        "-fx-font-weight: bold;" +
                                        "-fx-background-radius: 12;"
                        );
                    }

                    }
                }
            }
        }


    private void showGameOver(){

        Button playAgainButton = new Button("Spela igen");
        Stage gameOverStage = new Stage();
        gameOverStage.initStyle(StageStyle.UNDECORATED);
        gameOverStage.setTitle("");

        Label gameOverLabel = new Label("GAME OVER!");
        gameOverLabel.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-text-fill: #d32f2f;");


        VBox layout = new VBox();
        layout.setAlignment(Pos.CENTER);
        layout.setSpacing(20);
        layout.getChildren().add(gameOverLabel);
        layout.getChildren().add(playAgainButton);

        playAgainButton.setOnAction(event -> {
            gameOverStage.close();
            restartGame();

        });


        Scene gameOverScene = new Scene(layout, 300, 200);
        gameOverStage.setScene(gameOverScene);
        gameOverStage.show();
    }
    private void showWin(){
        Button playAgainButton = new Button("Spela igen");
        Stage winStage = new Stage();
        winStage.initStyle(StageStyle.UNDECORATED);
        winStage.setTitle("");

        Label winLabel = new Label(" YOU WIN!");
        winLabel.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-text-fill: green;");

        VBox layout = new VBox();
        layout.setAlignment(Pos.CENTER);
        layout.setSpacing(20);
        layout.getChildren().add(winLabel);
        layout.getChildren().add(playAgainButton);

        playAgainButton.setOnAction(event -> {
                winStage.close();
                restartGame();
            });
        Scene winScene = new Scene(layout, 300, 200);
        winStage.setScene(winScene);
        winStage.show();


    }
    private void restartGame(){
            gameboard = new Board();
            gameOver = false;

            for (int i = 0; i < 9; i++) {
                for (int j = 0; j < 9; j++) {
                    buttons[i][j].setText("");
                    buttons[i][j].setEffect(null);
                    buttons[i][j].setStyle(
                            "-fx-background-color: #16213B;" +
                                    "-fx-text-fill: #00E5FF;" +
                                    "-fx-font-size: 26px;" +
                                    "-fx-font-weight: bold;" +
                                    "-fx-background-radius: 12;" +
                                    "-fx-border-color: #00A8B5;" +
                                    "-fx-border-width: 1;" +
                                    "-fx-border-radius: 12;");
                    DropShadow neonGlow = new DropShadow();

                    neonGlow.setColor(Color.web("#00E5FF", 0.4));
                    neonGlow.setRadius(6);
                    neonGlow.setSpread(0.1);

                    buttons[i][j].setEffect(neonGlow);
                }
            }

            flagsPlaced = 0;
            mineCounter.setText("Minor kvar: " + (10 - flagsPlaced));
        }
}