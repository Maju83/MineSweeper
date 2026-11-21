import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class GameView {

    //??
    //fält
    private final Stage theStage;

    // konstruktor
    public GameView(Stage theStage) {
        this.theStage = theStage;
    }

    //Metoder
    public void forTheBox() {

//boxen
        HBox theBox = new HBox();
        theBox.setStyle("-fx-background-color: linear-gradient(to bottom, #A8B99A, #617B50, #263F52)");
        theBox.setAlignment(Pos.CENTER);
        theBox.setSpacing(10);


        Scene theScene = new Scene(theBox, 800, 400);
        theStage.setScene(theScene);
        theStage.show();
    }
}