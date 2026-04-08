package model.Square;

import model.Pawn.Pawn;
import model.card.PlayerColor;

public class Square {

    private int position;

    private PlayerColor color;

    private Pawn occupied;

    public Square(){

    }

    public Square(PlayerColor color){
        this.color = color;
        occupied = null;
    }

    /**
     * observer: check if square is empty
     * @return true if square is empty
     */
    public boolean isEmpty(){
        return occupied == null;
    }

    public boolean canPawnEnter(Square square){

        if (!square.isEmpty()){
            Pawn pawn = occupied;
            Square startSquare = pawn.findStartSquare(pawn.getPosition(),pawn.getColor());
            startSquare.addPawn(pawn);
            square.removePawn();
        }
        return true;
    }

    /**
     * transformer: sets a pawn on that square
     * @param pawn
     */
    public void addPawn(Pawn pawn){
        this.occupied = pawn;
    }

    /**
     * transformer: remove pawn from that square
     *
     */
    public void removePawn(){
        this.occupied = null;
    }

    /**
     * transformer: sets true if the square is taken
     * @param occupied
     */

    //public void setOccupied(boolean occupied){ this.occupied = occupied;}

    /**
     * accessor: returns if the pawn is taken
     * @return boolean
     */
    //public boolean getOccupied(){ return occupied;}

    /**
     * transformer: sets the position of pawn according to the picked card
     * @param position
     */


    public void setPosition(int position){ this.position = position;}

    /**
     * accessor: returns square's position
     * @return square's position
     */

    public int getPosition(){ return position;}

    /**
     * transformer: sets the color of the square
     * @param color player color
     */


    public void setColor(PlayerColor color){ this.color = color;}

    /**
     * accessor: returns the color of square
     * @return square's color
     */
    public PlayerColor getColor(){ return color;}
}
