package com.example.minesweeper;

import java.util.ArrayList;
import java.util.List;

public class Highscore {
    String playerName;
    long time;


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
