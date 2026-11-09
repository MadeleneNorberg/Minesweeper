package com.example.minesweeper;
import javafx.scene.input.MouseButton;
import Minesweeper.Board;
import Minesweeper.Square;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.scene.control.Alert;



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
                    gameboard.revealSquare(square.getRow(), square.getColumn());
                    updateBoard();

                    if(square.isHasMine()&& square.isOpened()){
                        gameOver=true;
                        System.out.println("Game over!");


                    }
                });
                button.setOnMouseClicked(event -> {
                    if(gameOver){
                        return;
                    }
                    if (event.getButton() == MouseButton.SECONDARY) {
                        if (!square.isOpened()) {
                            square.setFlagged(!square.isFlagged());
                            if (square.isFlagged()) {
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

}