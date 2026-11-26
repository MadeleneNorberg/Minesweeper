package com.example.minesweeper.highscore;
import java.io.FileNotFoundException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class HighscoreManager {


    private final List<Highscore> score = new ArrayList<>();

    public List<Highscore> getScore() {
        return List.copyOf(score);
    }

    public void addScore(Highscore result) {
        score.add(result);
        score.sort(Comparator.comparingLong(Highscore::getTime));
    }

    public void saveHighscores() {

        try (FileWriter writer = new FileWriter("highscores.txt");) {

            for (Highscore result : score) {
                writer.write(result.getPlayerName());
                writer.write(";");
                writer.write(String.valueOf(result.getTime()));
                writer.write("\n");

            }

        } catch (IOException e) {
            System.out.println("Kunde inte spara highscore!");
        }

    }
    public void loadHighscores() {
        try(BufferedReader reader = new BufferedReader(new FileReader("highscores.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length != 2) {
                    continue;
                }
                try{
                String name = parts[0];
                long time = Long.parseLong(parts[1]);
                Highscore result = new Highscore(name, time);
                score.add(result);
            }catch (NumberFormatException e){
                    System.out.println("Felaktigt format i highscore-filen!");
                }

                }
            score.sort(Comparator.comparingLong(Highscore::getTime));

        } catch (FileNotFoundException e) {
            // Highscore-filen kan saknas vid första starten.
        } catch (IOException e) {
            System.out.println("Kunde inte läsa highscore!");
        }
    }
}
