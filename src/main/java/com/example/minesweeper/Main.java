package com.example.minesweeper;

import Minesweeper.Board;
import Minesweeper.Square;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.sql.SQLOutput;

public class Main extends Application {
    Board gameboard = new Board();
    Button[][] buttons = new Button[9][9];
    @Override
    public void start(Stage stage) throws Exception {
        stage.setTitle("Minesweeper");
        GridPane board = new GridPane();
        Scene scene = new Scene(board ,600,600);
        stage.setScene(scene);
        stage.show();
        buttons[i][j] = button;








        for (int i = 0; i < 9; i++){

            for(int j = 0; j<9;j++){
                Button button = new Button();
                button.setPrefHeight(50);
                button.setPrefWidth(50);



                Square square = gameboard.getSquare(i, j);
                button.setOnAction(event -> {



                    if (!square.isOpened()&& !square.isFlagged()){
                        square.setOpened(true);


                        if (square.isHasMine()) {
                            button.setText("*");
                        }else{
                            button.setText(String.valueOf(square.getNearbyMines()));

                        }
                    }



                });

                board.add(button,j,i);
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
