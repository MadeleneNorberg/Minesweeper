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
import javafx.scene.control.Label;
import javafx.stage.StageStyle;



public class Main extends Application {
    Board gameboard = new Board();
    private Button[][] buttons = new Button[9][9];
    private boolean gameOver = false;

    @Override
    public void start(Stage stage) throws Exception {
        stage.setTitle("Minesweeper");
        GridPane board = new GridPane();
        Scene scene = new Scene(board, 600, 600);
        stage.setScene(scene);
        stage.show();


        for (int i = 0; i < 9; i++) {

            for (int j = 0; j < 9; j++) {
                Button button = new Button();
                buttons[i][j] = button;

                button.setPrefHeight(50);
                button.setPrefWidth(50);
                board.add(button, j, i);


                Square square = gameboard.getSquare(i, j);
                button.setOnAction(event -> {
                    if(gameOver){
                        return;
                    }
                    Square clickedSquare = gameboard.getSquare(square.getRow(), square.getColumn());
                    gameboard.revealSquare(square.getRow(), square.getColumn());
                    updateBoard();

                    if(clickedSquare.isHasMine()&& clickedSquare.isOpened()){
                        gameOver=true;
                        ShowGameOver();


                    }
                    else if (gameboard.hasWon()) {
                        gameOver = true;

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
                                button.setText("🚩");
                            } else {
                                button.setText("");
                            }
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
                    if (square.isHasMine()) {
                        buttons[i][j].setText("*");
                    } else {
                        buttons[i][j].setText(
                                String.valueOf(square.getNearbyMines())
                        );
                    }
                }
            }
        }
    }

    private void ShowGameOver(){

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
            gameboard = new Board();
            gameOver = false;
            for (int i = 0; i < 9; i++) {
                for (int j = 0; j < 9; j++) {
                    buttons[i][j].setText("");

                }
            }

        });


        Scene gameOverScene = new Scene(layout, 300, 200);
        gameOverStage.setScene(gameOverScene);
        gameOverStage.show();
    }
    private void Showwin(){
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
            gameboard = new Board();
            gameOver = false;
            for (int i = 0; i < 9; i++) {
                for (int j = 0; j < 9; j++) {
                    buttons[i][j].setText("");

                }
            }

        });
    }

}