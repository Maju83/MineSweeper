package main;


public class GameLogic {

//??
private final GameView myGameView;


public GameLogic(GameView myGameView){
    this.myGameView = myGameView;
    }

    public void beginGame(){
    myGameView.forTheBox();
    }
}
