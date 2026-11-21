import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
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

//frsgsr
        // Gridpanen

        GridPane myGridPane = new GridPane();
         myGridPane.setHgap(5);
         myGridPane.setVgap(5);
         myGridPane.setAlignment(Pos.CENTER);

         //knapparna att klicka på i spelplanen
        for (int gridRow = 0; gridRow < 10; gridRow++){
            for (int gridColumn = 0; gridColumn < 10; gridColumn++){
                Button gridButton = new Button();
                gridButton.setPrefSize(50,50);
                gridButton.setMaxSize(50, 50);
                gridButton.setMinSize(50, 50);

                myGridPane.add(gridButton, gridColumn, gridRow);
            }
        }
        theBox.getChildren().add(myGridPane);

        Scene theScene = new Scene(theBox, 1300, 800);
        theStage.setScene(theScene);
        theStage.show();
    }
}