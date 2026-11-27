package main;

import java.util.Random;

public class Board {

    // Själva spelplanen
    private Square[][] myGameBoard;


    public static final int MINES_IN_GAME = 8;

    public Board() {
        myGameBoard = new Square[10][10];

        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                myGameBoard[row][col] = new Square(row, col);
            }

        }

    }


    public void placeAllMines(int noMineYetRow, int noMineYetColumn) {
        Random randomMinesPlace = new Random();
        int minePlace = 0;

        for (int i = 0; minePlace < MINES_IN_GAME; i++) {
            int row = randomMinesPlace.nextInt(10);
            int column = randomMinesPlace.nextInt(10);

            if ((row != noMineYetRow || column != noMineYetColumn) && !myGameBoard[row][column].isMineButton()) {
                myGameBoard[row][column].setMineButton(true);

                minePlace++;
            }


        }

    }

    public Square getSquare(int row, int column) {
        return myGameBoard[row][column];
    }

    public int countNearbyMines(int row, int column) {
        int mineCounting = 0;
        for (int i = row - 1; i <= row + 1; i++)
            for (int j = column - 1; j <= column + 1; j++) {

                if (i >= 0 && i < 10 && j >= 0 && j < 10) {

                    if (i == row && j == column) {
                        continue;
                    }


                    if (myGameBoard[i][j].isMineButton()) {
                        mineCounting++;
                    }
                }


            }


        return mineCounting;

    }
    public void restartBoard(){
        for (int row = 0; row < 10; row++){
            for (int column = 0; column < 10; column++){
                myGameBoard[row][column] = new Square(row, column);
            }
        }

    }



}
