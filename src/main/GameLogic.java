package main;


import java.util.ArrayList;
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



    public void reveal (Square square){
    reveal(square.getRow(), square.getColumn());
}

    public void reveal(int row, int column) {
        reveal(row, column, true);
    }
    public void reveal(int row, int column, boolean clickedSquare){

    if (!minePlaced) {
        theBoard.placeAllMines(row, column);
        minePlaced = true;
        System.out.println("Alla minor placerade!");

    }
        Square squareAgain = theBoard.getSquare(row, column);

        if( squareAgain.isOpenButton() || squareAgain.isFlagButton()) {
            return;
        }

        if (squareAgain.isMineButton()) {

            System.out.println("Snäll square öppnad: " + squareAgain.isOpenButton());

            if(clickedSquare){
                myGameView.showTheMine(row, column);
            }
            else{
                toggleFlag(row, column, clickedSquare);
            }
        }
        else {
            squareAgain.setOpenButton(true);
            myGameView.showClickedSquare(row, column);

            System.out.println("Snäll square öppnad: " + squareAgain.isOpenButton());

            int nearbyMines = theBoard.countNearbyMines(row, column);

            if (nearbyMines>0){
                myGameView.closeMinesNumber(row, column, nearbyMines);
            }

            System.out.println("Läskiga minor nära: " + nearbyMines + "st.");
            System.out.println("Klickade på rad: " + row + " column: " + column);

            if (!clickedSquare && nearbyMines >0) {
                List<Square> adjacentSquares =
                        getAdjacentSquares(row, column);
                for (Square adjacent : adjacentSquares) {
                    if (adjacent.isMineButton()) {
                        toggleFlag(adjacent.getRow(), adjacent.getColumn(), false);
                    }
                }
            }
            if (nearbyMines == 0) {
                List<Square> adjacentSquares =
                        getAdjacentSquares(row, column);


                for (Square adjacent : adjacentSquares) {
                    reveal(adjacent.getRow(), adjacent.getColumn(), false);
                }
            }


        }
            }
            public List<Square> getAdjacentSquares( int row, int column){
            List<Square> adjacentSquares = new ArrayList<>();

            for (int i = row - 1; i <= row + 1; i++)
                for (int j = column - 1; j <= column + 1; j++) {

                    if (i >= 0 && i < 10 && j >= 0 && j < 10) {
                        if (i != row || j != column) {
                            adjacentSquares.add(theBoard.getSquare(i, j));
                        }
                    }
                }
            return adjacentSquares;
        }

public void toggleFlag(int row, int column, boolean clickedSquare){
    Square square = theBoard.getSquare(row, column);

    if(square.isMineButton() && ! clickedSquare){
        square.setFlagButton(true);
        myGameView.showTheFlag(row, column);
    }



}
            }




