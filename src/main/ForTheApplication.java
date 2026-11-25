package main;

import javafx.application.Application;
import javafx.stage.Stage;

public class ForTheApplication extends Application {

//hhd

    @Override
    public void start(Stage theStage) {
    theStage.setTitle("ForestSweeper");
    theStage.setResizable(false);

    Board theBoard = new Board();

    GameView theGameView = new GameView(theStage);
    GameLogic theGame = new GameLogic(theGameView, theBoard);
    theGame.beginGame();
    }

}
