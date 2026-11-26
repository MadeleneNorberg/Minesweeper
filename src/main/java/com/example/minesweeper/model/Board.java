package com.example.minesweeper.model;

import java.util.Random;

public class Board {

    private final Square[][] squares = new Square[9][9];
    private boolean firstClick = true;
    private int flagsPlaced = 0;
    private boolean gameOver = false;

    public Board() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                squares[i][j] = new Square(i, j);

            }
        }

    }

    public boolean isGameOver() {
        return gameOver;
    }

    public int getFlagsPlaced() {
        return flagsPlaced;
    }

    public void toggleFlag(int row, int column) {
        Square square = getSquare(row, column);
        if (square.isOpened()|| gameOver) {
            return;
        }
        if (flagsPlaced < 10 || square.isFlagged()) {
            square.setFlagged(!square.isFlagged());

            if (square.isFlagged()) {
                flagsPlaced++;
            } else {
                flagsPlaced--;
            }

        }

    }

    private void countNearbyMines(int row, int column) {
        int count = 0;
        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                int neighborRow = row + dr;
                int neighborColumn = column + dc;
                if (dr == 0 && dc == 0) {
                    continue;
                }
                if (neighborRow >= 0 && neighborRow < 9 &&
                        neighborColumn >= 0 && neighborColumn < 9) {
                    if (squares[neighborRow][neighborColumn].hasMine()) {
                        count++;

                    }
                }

            }
        }
        squares[row][column].setNearbyMines(count);
    }

    public Square getSquare(int row, int column) {
        return squares[row][column];
    }

    public void revealSquare(int row, int column) {

        Square square = getSquare(row, column);

        if (square.isOpened() || square.isFlagged()|| gameOver) {
            return;
        }
        if (firstClick) {
            placeMines(row, column);
            firstClick = false;
        }

        square.setOpened(true);
        if (square.hasMine()) {
            gameOver = true;
            return;
        }


        if (square.getNearbyMines() == 0) {


            for (int dr = -1; dr <= 1; dr++) {
                for (int dc = -1; dc <= 1; dc++) {


                    if (dr == 0 && dc == 0) {
                        continue;
                    }


                    int neighborRow = row + dr;
                    int neighborColumn = column + dc;


                    if (neighborRow >= 0 && neighborRow < 9 &&
                            neighborColumn >= 0 && neighborColumn < 9) {


                        revealSquare(neighborRow, neighborColumn);
                    }
                }
            }
        }
        if (hasWon()) {
            gameOver = true;
        }
    }

    private void placeMines(int firstRow, int firstColumn) {
        Random random = new Random();
        int minePlaced = 0;

        while (minePlaced < 10) {
            int row = random.nextInt(9);
            int column = random.nextInt(9);

            if (!squares[row][column].hasMine() &&
                    !(row == firstRow && column == firstColumn)) {

                squares[row][column].setHasMine(true);
                minePlaced++;
            }
        }
        for (int row = 0; row < 9; row++) {
            for (int column = 0; column < 9; column++) {
                countNearbyMines(row, column);

            }
        }
    }

    public boolean hasWon() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                Square square = getSquare(i, j);

                if (!square.hasMine() && !square.isOpened()) {
                    return false;
                }
            }
        }
        return true;
    }


}


