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


    //fält
    private final Stage theStage;
    private Button[][] theButtons = new Button[10][10];

    // konstruktor
    public GameView(Stage theStage) {
        this.theStage = theStage;
    }

    //Metoder
    public void forTheBox(GameLogic theGame) {

//boxen


        HBox theBox = new HBox();
        theBox.setStyle("-fx-background-image: url('/pictures/bakgrund1.jpg');" +
                "-fx-background-size: cover;" +
                "-fx-background-position: center;");
        theBox.setAlignment(Pos.CENTER);
        theBox.setSpacing(10);

        Image logo = new Image(getClass().getResourceAsStream("/pictures/logga.png"));

        ImageView logoPic = new ImageView(logo);
        logoPic.setFitWidth(200);
        logoPic.setFitHeight(200);
        logoPic.setPreserveRatio(true);


        // Gridpanen

        GridPane myGridPane = new GridPane();
        myGridPane.setHgap(0);
        myGridPane.setVgap(0);
        myGridPane.setAlignment(Pos.CENTER);

        //myGridPane.setStyle("-fx-background-color: #123D25;");

        Image uncklickedMoss = new Image(getClass().getResourceAsStream("/pictures/oklickadMossa.png"));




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
                                "-fx-background-insets: 0;" +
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

        logoPic.setTranslateX(-200);
        logoPic.setTranslateY(-150);

        Scene theScene = new Scene(theBox, 1300, 900);
        theStage.setScene(theScene);
        theStage.show();
    }
        public void showClickedSquare(int row, int column){
        Button button = theButtons[row][column];
//?
            button.setGraphic(null);
            button.setText("");
            button.setStyle(
                    "-fx-background-color: transparent;"+
                            "-fx-border-color: #154D27;" +
                            "-fx-border-width: 2px;"
            );
        }

        public void showTheFlag(int row, int column){
            Image flag = new Image(getClass().getResourceAsStream("/pictures/flagga.jpg"));
            ImageView flagShown= new ImageView((flag));
            flagShown.setFitHeight(88);
            flagShown.setFitWidth(88);

            theButtons[row][column].setGraphic(flagShown);
        }

        public void showTheMine(int row, int column){
            Image mine = new Image(getClass().getResourceAsStream("/pictures/mina.jpg"));
            ImageView mineShown= new ImageView((mine));
            mineShown.setFitHeight(88);
            mineShown.setFitWidth(88);

            theButtons[row][column].setGraphic(mineShown);

    }

    public void closeMinesNumber(int row, int column, int number){

        Button button = theButtons[row][column];

        button.setGraphic(null);



        button.setText(String.valueOf(number));

        button.setPadding(javafx.geometry.Insets.EMPTY);
        button.setMinSize(88, 88);
        button.setMaxSize(88, 88);
        button.setPrefSize(88, 88);


        button.setStyle(
                       "-fx-font-size: 50px;" +
                        "-fx-font-weight: bold;"+
                            "-fx-background-color: transparent;" +
                               "-fx-text-fill: black;" +
                               "-fx-border-color: #154D27;"+
                               "-fx-border-width: 2px;"

        );
    }
}