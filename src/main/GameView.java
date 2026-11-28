package main;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;


public class GameView {


    //fält
    private final Stage theStage;
    private final Button[][] theButtons = new Button[10][10];
    private Label mineCounterLabel;
    private static final int SQUARE_SIZE = 84;

    // konstruktor
    public GameView(Stage theStage) {
        this.theStage = theStage;
    }

    //Metoder
    public void forTheBox(GameLogic theGame) {

        HBox theBox = new HBox();
        theBox.setStyle("-fx-background-image: url('/pictures/bakgrund1.jpg');" +
                "-fx-background-size: cover;" +
                "-fx-background-position: center;");
        theBox.setAlignment(Pos.CENTER);
        theBox.setSpacing(10);


        mineCounterLabel = new Label("Minor kvar: " + Board.MINES_IN_GAME);

        DropShadow textOutline = new DropShadow();
        textOutline.setColor(Color.WHEAT);
        textOutline.setRadius(2);
        textOutline.setSpread(0.8);
        mineCounterLabel.setEffect(textOutline);

        Button startNewGameButton = new Button("Börja om");

        startNewGameButton.setStyle(
                "-fx-background-color: #244B32;"+
                "-fx-text-fill: wheat;" +
                        "-fx-font-size: 18px;"+
                        "-fx-font-weight: bold;"+
                        "-fx-background-radius:12px;"+
                        "-fx-border-color: wheat;"+
                        "-fx-padding: 3px 10px;"+
                        "-fx-border-width: 3px;"


        );


        startNewGameButton.setOnAction(event ->{
            theGame.startNewGame();
        });


        mineCounterLabel.setStyle(
                "-fx-font-size:25px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: black;"


        );



        // Gridpanen

        GridPane myGridPane = new GridPane();
        myGridPane.setHgap(0);
        myGridPane.setVgap(0);
        myGridPane.setAlignment(Pos.CENTER);

        myGridPane.setStyle(

                "-fx-background-color: rgba(20, 61, 37, 0.45);"+
                "-fx-border-color: wheat;"+
                        "-fx-border-width: 3px;"
        );



        Image uncklickedMoss = new Image(getClass().getResourceAsStream("/pictures/oklickadMossa.png"));




        //knapparna att klicka på i spelplanen
        for (int gridRow = 0; gridRow < 10; gridRow++){
            for (int gridColumn = 0; gridColumn < 10; gridColumn++){

                ImageView mossUnclicked = new ImageView(uncklickedMoss);
                Button gridButton = new Button();

                theButtons[gridRow][gridColumn] = gridButton;

                gridButton.setGraphic(mossUnclicked);

                mossUnclicked.setFitHeight(SQUARE_SIZE);
                mossUnclicked.setFitWidth(SQUARE_SIZE);

                gridButton.setPrefSize(SQUARE_SIZE, SQUARE_SIZE);
                gridButton.setMaxSize(SQUARE_SIZE, SQUARE_SIZE);
                gridButton.setMinSize(SQUARE_SIZE, SQUARE_SIZE);

                gridButton.setStyle(
                        "-fx-background-color:  transparent;" +
                                "-fx-background-insets: 0;" +
                                "-fx-border-color: wheat;" +
                                "-fx-border-width: 2px;"+
                                "-fx-border-style: solid;"
                );



                final int row = gridRow;
                final int column = gridColumn;
                gridButton.setOnAction(event -> {
                    theGame.openSquare(row, column);
                });

                gridButton.setOnMouseClicked(event -> {
                    if (event.getButton() == MouseButton.SECONDARY) {
                        theGame.toggleFlag(row, column);
                        event.consume();
                    }
                });

                myGridPane.add(gridButton, gridColumn, gridRow);

            }
        }

        HBox upperBanner = new HBox(20);
        upperBanner.setAlignment(Pos.CENTER);
        upperBanner.getChildren().addAll(mineCounterLabel, startNewGameButton);

        VBox gameBox = new VBox(10);
        gameBox.setAlignment(Pos.CENTER);

        gameBox.getChildren().addAll(upperBanner, myGridPane);


        theBox.getChildren().add(gameBox);

        //logoPic.setTranslateX(-200);
        //logoPic.setTranslateY(-150);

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
                            "-fx-border-color: wheat;" +
                            "-fx-border-width: 2px;"
            );
        }

        public void showTheFlag(int row, int column){
            Image flag = new Image(getClass().getResourceAsStream("/pictures/flagga.jpg"));
            ImageView flagShown= new ImageView((flag));
            flagShown.setFitHeight(SQUARE_SIZE);
            flagShown.setFitWidth(SQUARE_SIZE);

            theButtons[row][column].setGraphic(flagShown);
        }

        public void showTheMine(int row, int column){
            Image mine = new Image(getClass().getResourceAsStream("/pictures/mina.jpg"));
            ImageView mineShown= new ImageView((mine));
            mineShown.setFitHeight(SQUARE_SIZE);
            mineShown.setFitWidth(SQUARE_SIZE);

            theButtons[row][column].setGraphic(mineShown);

    }

        public void removeTheFlag(int row, int column){
            Image unClickedMoss = new Image(getClass().getResourceAsStream("/pictures/oklickadMossa.png"));

            ImageView mossUnCklicked = new ImageView(unClickedMoss);
            mossUnCklicked.setFitHeight(SQUARE_SIZE);
            mossUnCklicked.setFitWidth(SQUARE_SIZE);

            theButtons[row][column].setGraphic(mossUnCklicked);

        }



    public void closeMinesNumber(int row, int column, int number){

        Button button = theButtons[row][column];

        button.setGraphic(null);



        button.setText(String.valueOf(number));


        DropShadow whiteOutline = new DropShadow();
        whiteOutline.setColor(Color.WHEAT);
        whiteOutline.setRadius(2);
        whiteOutline.setSpread(0.8);

        button.setEffect(whiteOutline);


        button.setPadding(javafx.geometry.Insets.EMPTY);


        button.setStyle(
                       "-fx-font-size: 50px;" +
                        "-fx-font-weight: bold;"+
                            "-fx-background-color: transparent;" +
                               "-fx-text-fill: black;" +
                               "-fx-border-color: wheat;"+
                               "-fx-border-width: 2px;"

        );
    }

    public void mineCounterCounting(int minesLeft){
        mineCounterLabel.setText("Minor kvar: " + minesLeft);


    }

    public void whenGameOver(GameLogic theGame) {
        Image gameOverPic = new Image(getClass().getResourceAsStream("/pictures/gameover.gif"));

        ImageView gameOverPicView = new ImageView(gameOverPic);

        gameOverPicView.setFitWidth(250);
        gameOverPicView.setFitHeight(250);
        gameOverPicView.setPreserveRatio(true);

        Alert gameOverAlert = new Alert(Alert.AlertType.INFORMATION);
        gameOverAlert.setTitle("Slut på spelet!");
        gameOverAlert.setHeaderText("Ånej!");
        gameOverAlert.setContentText("Det gick åt skogen!");
        gameOverAlert.setGraphic(gameOverPicView);

        gameOverAlert.showAndWait();
        questionNewGame(theGame);
    }

public void whenSuccess(GameLogic theGame){
            Image successPic = new Image(getClass().getResourceAsStream("/pictures/vinst.gif"));

            ImageView successPicView = new ImageView(successPic);

            successPicView.setFitWidth(250);
            successPicView.setFitHeight(250);
            successPicView.setPreserveRatio(true);


            Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
            successAlert.setTitle("Vinst!");
            successAlert.setHeaderText("Svamplycka!");
            successAlert.setContentText("Det blir kantarelltoast till middag.");
            successAlert.setGraphic(successPicView);

            successAlert.showAndWait();
            questionNewGame(theGame);

        }
        public void startNewBoard() {
            Image unClickedMoss = new Image(getClass().getResourceAsStream("/pictures/oklickadMossa.png"));

            for (int row = 0; row < 10; row++) {
                for (int column = 0; column < 10; column++) {

                    Button button = theButtons[row][column];


                    ImageView mossUnCklicked = new ImageView(unClickedMoss);
                    mossUnCklicked.setFitHeight(SQUARE_SIZE);
                    mossUnCklicked.setFitWidth(SQUARE_SIZE);

                    button.setGraphic(mossUnCklicked);

                    button.setText("");
                    button.setEffect(null);


                    button.setStyle(
                            "-fx-background-color:  transparent;" +
                                    "-fx-background-insets: 0;" +
                                    "-fx-border-color: wheat;" +
                                    "-fx-border-width: 2px;" +
                                    "-fx-border-style: solid;");

                    button.setPadding(javafx.geometry.Insets.EMPTY);

                }

            }
            mineCounterLabel.setText("Minor kvar: " + Board.MINES_IN_GAME);
        }

        private void questionNewGame(GameLogic theGame) {

            ButtonType yes = new ButtonType("Japp");
            ButtonType no = new ButtonType("Näpp");

            Alert makeNewGameAlert = new Alert(Alert.AlertType.CONFIRMATION);


            makeNewGameAlert.setTitle("Hmmm...");
            makeNewGameAlert.setHeaderText("Men nudå?");
            makeNewGameAlert.setContentText("Ska vi gå på en ny svampjakt?");

            makeNewGameAlert.getButtonTypes().setAll(yes, no);


            ButtonType answerNewGame = makeNewGameAlert.showAndWait().orElse(no);

            if (answerNewGame == yes) {
                theGame.startNewGame();
            }
        }
        }

