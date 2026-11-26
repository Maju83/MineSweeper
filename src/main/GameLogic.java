package main;


import java.util.List;

public class GameLogic {

private final GameView myGameView;
private final Board theBoard;
private boolean minePlaced = false;





public GameLogic(GameView myGameView, Board theBoard){
    this.myGameView = myGameView;
    this.theBoard = theBoard;


    }

    public void beginGame(){

    myGameView.forTheBox(this);
    }

    public void openSquare(int row, int column){
    reveal(row, column);



    }
    /*Square mySquare = theBoard.getSquare(row, column);

        if (mySquare.isMineButton()) {
            System.out.println("Nämen, usch och fy!");
            System.out.println("Elak square öppnad: " + mySquare.isOpenButton());
        }
        else{
            mySquare.setOpenButton(true);
            System.out.println("Trygg och säker mossa!");

            System.out.println("Snäll square öppnad: " + mySquare.isOpenButton());

            int nearbyMines = theBoard.countNearbyMines(row, column);
            System.out.println("Läskiga minor nära: " + nearbyMines + "st.");
        }
        } */

    public void reveal(int row, int column){


    if (!minePlaced) {
        theBoard.placeAllMines(row, column);
        minePlaced = true;
    }
        Square squareAgain = theBoard.getSquare(row, column);

        if( squareAgain.isOpenButton() || squareAgain.isFlagButton()){
            return;
        }
        if (squareAgain.isMineButton()){
            return;
        }
        squareAgain.setOpenButton(true);

        int nearbyMines = theBoard.countNearbyMines(row, column);
        if (nearbyMines == 0) {
          //  List<Square> adjacentSquares =
         //           getAdjacentSquares(row, column);

          //  for (Square adjacent : adjacentSquares){
                //reveal(adjacent);
            }


    }
        }



