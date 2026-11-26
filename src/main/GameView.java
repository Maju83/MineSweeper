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
    private Button[][] theButtons = new Button[10][10];

    // konstruktor
    public GameView(Stage theStage) {
        this.theStage = theStage;
    }

    //Metoder
    public void forTheBox(GameLogic theGame) {

        public void showClickedSquare(int row, int column){
            Image clickedMoss = new Image(getClass().getResourceAsStream("/pictures/klickadMossa.png"));

            ImageView mossClicked= new ImageView((clickedMoss));
            mossClicked.setFitHeight(88);
            mossClicked.setFitWidth(88);

            theButtons[row][column].setGraphic(mossClicked);
        }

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


         Image uncklickedMoss = new Image(getClass().getResourceAsStream("/pictures/oklickadMossa.png"));




        Image mine = new Image(getClass().getResourceAsStream("/pictures/mina.jpg"));
        Image flag = new Image(getClass().getResourceAsStream("/pictures/flagga.jpg"));

        //ImageView minePic = new ImageView(mine);
        //ImageView flagPic = new ImageView(flag);

         //knapparna att klicka på i spelplanen
        for (int gridRow = 0; gridRow < 10; gridRow++){
            for (int gridColumn = 0; gridColumn < 10; gridColumn++){

                ImageView mossUnclicked = new ImageView(uncklickedMoss);
                Button gridButton = new Button();

                theButtons[gridRow][gridColumn] = gridButton;

                gridButton.setGraphic(mossUnclicked);

                mossUnclicked.setFitHeight(88);
                mossUnclicked.setFitWidth(88);

                gridButton.setPrefSize(88,88);
                gridButton.setMaxSize(88,88);
                gridButton.setMinSize(88,88);

                gridButton.setStyle(
                        "-fx-background-color:  transparent;" +
                                "-fx-backrgound-insets: 0;" +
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