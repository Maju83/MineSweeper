import javafx.application.Application;
import javafx.stage.Stage;

public class ForTheApplication extends Application {

    public void startsGame(Stage theStage) {
    theStage.setTitle("ForestSweeper");
    theStage.setResizable(false);
    GameView theGameView = new GameView(theStage);
    GameLogic theGame = new GameLogic(theGameView);
    theGame.beginGame();
    }
    //??
}
