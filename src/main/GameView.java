package main;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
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
    public void forTheBox(GameLogic theGame) {

//boxen

        Image background = new Image(getClass().getResourceAsStream("/pictures/bakgrund1.jpg"));
        ImageView backgroundPic = new ImageView(background);


        HBox theBox = new HBox();
        theBox.setStyle("-fx-background-image: url('/pictures/bakgrund1.jpg');" +
                "-fx-background-size: cover;" +
                "-fx-background-position: center;");
        theBox.setAlignment(Pos.CENTER);
        theBox.setSpacing(10);


        // Gridpanen

        GridPane myGridPane = new GridPane();
         myGridPane.setHgap(0);
         myGridPane.setVgap(0);
         myGridPane.setAlignment(Pos.CENTER);


         Image moss = new Image(getClass().getResourceAsStream("/pictures/mossa.jpg"));
        //Image mine = new Image(getClass().getResourceAsStream("/pictures/mine.jpg"));
        //Image flag = new Image(getClass().getResourceAsStream("/pictures/flag.jpg"));

        //ImageView minePic = new ImageView(mine);
        //ImageView flagPic = new ImageView(flag);

         //knapparna att klicka på i spelplanen
        for (int gridRow = 0; gridRow < 10; gridRow++){
            for (int gridColumn = 0; gridColumn < 10; gridColumn++){

                ImageView mossPic = new ImageView(moss);
                Button gridButton = new Button();

                gridButton.setGraphic(mossPic);;

                mossPic.setFitHeight(80);
                mossPic.setFitWidth(80);

                gridButton.setPrefSize(88,88);
                gridButton.setMaxSize(88,88);
                gridButton.setMinSize(88,88);

                gridButton.setStyle(
                        "-fx-border-color: #154D27;" +
                        "-fx-border-width: 2px;"+
                        "-fx-border-style: solid;"


                );

                final int row = gridRow;
                final int column = gridColumn;
                gridButton.setOnAction(event -> {
                    theGame.openSquare(row, column);
                });
                myGridPane.add(gridButton, gridColumn, gridRow);

            }
        }
        theBox.getChildren().add(myGridPane);

        Scene theScene = new Scene(theBox, 1300, 900);
        theStage.setScene(theScene);
        theStage.show();
    }
}