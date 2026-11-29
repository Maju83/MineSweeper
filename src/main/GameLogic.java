package main;


import java.util.ArrayList;
import java.util.List;

public class GameLogic {

    private final GameView myGameView;
    private final Board theBoard;
    private boolean minePlaced = false;
    private int minesLeft = Board.MINES_IN_GAME;
    private boolean gameOver = false;


    public GameLogic(GameView myGameView, Board theBoard) {
        this.myGameView = myGameView;
        this.theBoard = theBoard;


    }

    public void beginGame() {

        myGameView.forTheBox(this);
    }

    public void openSquare(int row, int column) {
        reveal(row, column);


    }




    public void reveal(int row, int column) {
        reveal(row, column, true);
    }

    private void reveal(int row, int column, boolean clickedSquare) {

        if (gameOver) {
            return;
        }

        Square squareAgain = theBoard.getSquare(row, column);

        if (squareAgain.isOpenButton() || squareAgain.isFlagButton()) {
            return;
        }

        if (!minePlaced) {
            theBoard.placeAllMines(row, column);
            minePlaced = true;


        }

        if (squareAgain.isMineButton()) {



            if (clickedSquare) {
                gameOver = true;
                myGameView.showTheMine(row, column);
                myGameView.whenGameOver(this);
                return;
            } else {
                return;
            }
        } else {
            squareAgain.setOpenButton(true);
            myGameView.showClickedSquare(row, column);


            int nearbyMines = theBoard.countNearbyMines(row, column);

            if (nearbyMines > 0) {
                myGameView.closeMinesNumber(row, column, nearbyMines);
            }




            if (nearbyMines == 0) {
                List<Square> adjacentSquares =
                        getAdjacentSquares(row, column);


                for (Square adjacent : adjacentSquares) {
                    reveal(adjacent.getRow(), adjacent.getColumn(), false);
                }
            }
            success();

        }
    }

    private List<Square> getAdjacentSquares(int row, int column) {
        List<Square> adjacentSquares = new ArrayList<>();

        for (int i = row - 1; i <= row + 1; i++){
            for (int j = column - 1; j <= column + 1; j++) {

                if (i >= 0 && i < 10 && j >= 0 && j < 10) {
                    if (i != row || j != column) {
                        adjacentSquares.add(theBoard.getSquare(i, j));
                    }
                }
            }
            }
        return adjacentSquares;
    }

    public void toggleFlag(int row, int column) {
        if (gameOver) {
            return;
        }

        Square square = theBoard.getSquare(row, column);

        if (square.isOpenButton()) {
            return;
        }
        if (square.isFlagButton()) {
            square.setFlagButton(false);
            minesLeft++;
            myGameView.removeTheFlag(row, column);
        } else {

            if (minesLeft == 0) {
                return;
            }

            square.setFlagButton(true);
            minesLeft--;
            myGameView.showTheFlag(row, column);
        }

        myGameView.mineCounterCounting(minesLeft);
    }


    private void success() {

        if (gameOver) {
            return;
        }

        for (int row = 0; row < 10; row++) {
            for (int column = 0; column < 10; column++) {

                Square square = theBoard.getSquare(row, column);

                if (!square.isMineButton() && !square.isOpenButton()) {
                    return;
                }
            }
        }
        gameOver = true;
        myGameView.whenSuccess(this);
    }

    public void startNewGame() {
        theBoard.restartBoard();
        minePlaced = false;
        minesLeft = Board.MINES_IN_GAME;
        gameOver = false;

        myGameView.startNewBoard();
    }


}

