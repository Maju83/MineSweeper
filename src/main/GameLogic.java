package main;


import java.util.List;

public class GameLogic {

private final GameView myGameView;
private final Board theBoard;

public GameLogic(GameView myGameView, Board theBoard){
    this.myGameView = myGameView;
    this.theBoard = theBoard;

    }

    public void beginGame(){

    myGameView.forTheBox(this);
    }

    public void openSquare(int row, int column){
    Square mySquare = theBoard.getSquare(row, column);

        if (mySquare.isMineButton()) {
            System.out.println("Nämen, usch och fy!");
            System.out.println("Elak square öppnad: " + mySquare.isOpenButton());
        }
        else{
            mySquare.setOpenButton(true);
            System.out.println("Trygg och säker mossa!");

            System.out.println("Snäll square öppnad: " + mySquare.isOpenButton());
        }
        }

    public void reaveal(Square square){
        if( square.isRevealed() || square.isFlagged()){
            return;
        }
        square.setRevealed(true);
        if (square.getNearbyMines() == 0) {
            List<Square adjacent =
                    getAdjacentSquares(square.getRow(), square.getColumn());

            for (Square adjacent : adjacentSquares){
                reveal(adjacent);
            }


    }
        }
    }

