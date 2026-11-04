package Minesweeper;

public class Board {

    private Square[][]  squares;

    public Board (){
        this.squares = new Square[9][9];
        for ( int i = 0; i < 9; i++){
            for (int j = 0; j < 9; j++){
                squares [i][j] = new Square(i,j);

            }
        }
    }
    public Square getSquare(int row, int column){
        return squares[row][column];
    }
}
