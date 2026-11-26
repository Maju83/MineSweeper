package main;


//En ruta på spelplanen
public class Square {

    private int row;
    private int column;
    private boolean openButton;
    private boolean mineButton;
    private boolean flagButton;

    public Square(int row, int column, boolean openButton, boolean flagButton, boolean mineButton) {
        this.row = row;
        this.column = column;
        this.openButton = openButton;
        this.flagButton = flagButton;
        this.mineButton = mineButton;
    }
    public Square(int row, int column) {
        this.row = row;
        this.column = column;
    }




    public int getRow() {
        return row;
    }


    public int getColumn() {
        return column;
    }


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


