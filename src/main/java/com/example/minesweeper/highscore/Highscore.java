package com.example.minesweeper.highscore;


public class Highscore {
    private final String playerName;
    private final long time;

    public Highscore(String playerName, long time){
        this.playerName = playerName;
        this.time = time;
    }

    public String getPlayerName() {
        return playerName;
    }

    public long getTime() {
        return time;
    }
}
