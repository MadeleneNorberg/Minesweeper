package Minesweeper;
import java.util.Random;

public class Board {

    private Square[][]  squares;
    Random random = new Random();

    public Board (){
        this.squares = new Square[9][9];
        for ( int i = 0; i < 9; i++){
            for (int j = 0; j < 9; j++){
                squares [i][j] = new Square(i,j);

            }
        }
        for (int i =0; i < 10; i++){
            int row = random.nextInt(9);
            int column = random.nextInt(9);
            squares[row][column].setHasMine(true);

            if(!squares[row][column].isHasMine()){
                squares[row][column].setHasMine(true);
            }
        }

    }

    public Square getSquare(int row, int column){
        return squares[row][column];
    }
}
