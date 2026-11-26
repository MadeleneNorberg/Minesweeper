package com.example.minesweeper.model;

public class Square {
    private boolean hasMine;
    private boolean isOpened;
    private boolean isFlagged;
    private final int row;
    private final int column;
    private int nearbyMines;

    public Square(int row, int column ){
        this.row = row;
        this.column = column;

    }

    public int getRow() {
        return row;
    }


    public int getColumn() {
        return column;
    }

    public boolean hasMine() {
        return hasMine;
    }

    public void setHasMine(boolean hasMine) {
        this.hasMine = hasMine;
    }

    public boolean isOpened() {
        return isOpened;
    }

    public void setOpened(boolean opened) {
        isOpened = opened;
    }

    public boolean isFlagged() {
        return isFlagged;
    }

    public void setFlagged(boolean flagged) {
        isFlagged = flagged;
    }

    public int getNearbyMines() {
        return nearbyMines;
    }

    public void setNearbyMines(int nearByMines) {
        this.nearbyMines = nearByMines;
    }
}
