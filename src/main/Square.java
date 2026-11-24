package main;


//En ruta på spelplanen
public class Square {


    private boolean openButton;
    private boolean mineButton;
    private boolean flagButton;

    public Square(boolean openButton, boolean flagButton, boolean mineButton) {
        this.openButton = openButton;
        this.flagButton = flagButton;
        this.mineButton = mineButton;
    }

    public Square(){}

    public boolean isOpenButton() {
        return openButton;
    }

    public void setOpenButton(boolean openButton) {
        this.openButton = openButton;
    }

    public boolean isMineButton() {
        return mineButton;
    }

    public void setMineButton(boolean mineButton) {
        this.mineButton = mineButton;
    }

    public boolean isFlagButton() {
        return flagButton;
    }

    public void setFlagButton(boolean flagButton) {
        this.flagButton = flagButton;
    }
}
