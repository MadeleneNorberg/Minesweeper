package com.example.minesweeper.view;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.control.Label;
import javafx.util.Duration;

public class GameTimer {
    private long startTime;
    private boolean timerStarted = false;
    private Timeline timer;

    public long getElapsedTime (){
        return (System.currentTimeMillis() - startTime) /1000;

    }
    public void start() {
        if (!timerStarted) {
            startTime = System.currentTimeMillis();
            timerStarted = true;
            timer.play();
        }
    }
    public void setupTimer(Label timeLabel){
        timer = new Timeline(
                new KeyFrame(Duration.seconds(1), event -> {
                    timeLabel.setText("Tid: " + getElapsedTime()+ " s");
                })
        );

        timer.setCycleCount(Timeline.INDEFINITE);
    }
    public void stop() {
        timer.stop();
    }
    public void reset(){
        stop();
        timerStarted= false;

    }

}
