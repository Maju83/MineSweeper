package main;

import java.util.Random;

public class Board {

// Själva spelplanen
    private Square [][] myGameBoard;


 private static final int MINES_IN_GAME =8;

 public Board(){
     myGameBoard = new Square[10][10];

     for(int row = 0; row < 10; row++){
         for (int col = 0; col < 10; col++){
             myGameBoard[row][col] = new Square();
         }

     }
     placeAllMines();
 }


 private void placeAllMines() {
     Random randomMinesPlace = new Random();
     int minePlace = 0;

     for (int i = 0; minePlace < MINES_IN_GAME; i++) {
         int row = randomMinesPlace.nextInt(10);
         int column = randomMinesPlace.nextInt(10);

         if (!myGameBoard[row][column].isMineButton()) {
             myGameBoard[row][column].setMineButton(true);
             minePlace++;
         }


     }

 }

 public Square getSquare(int row, int column){
     return myGameBoard[row][column];
 }
}
