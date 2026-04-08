package model.Pawn;

import model.Board.Board;
import model.Player.Player;
import model.Square.EndSlideSquare;
import model.Square.Square;
import model.Square.StartSquare;
import model.card.PlayerColor;

import static model.Board.Board.squares;
import static model.card.PlayerColor.YELLOW;

public class Pawn {

    private PlayerColor color;

    private int position;

    private boolean clockwise;

    private boolean myChoice;

    private boolean hasFinished;

    private Square currentSquare;

    /**
     * constructor: creates a pawn with given coordinates
     * @param position coordinate
     * @param color coordinate
     */

    public Pawn(int position, PlayerColor color){

        this.color = color;
        this.position = position;
        this.hasFinished = false;
        this.clockwise = true;
        this.myChoice = false;
        this.currentSquare = findStartSquare(position,color);

    }

    public boolean isInStart(){

        return currentSquare instanceof StartSquare;
    }

    public void moveToStart(){

        Square startSquare ; //each start square depends on color
        if (this.getColor() == YELLOW){
            startSquare = squares[4][0];
        } else {
            startSquare = squares[35][0];
        }

        if (startSquare != null){
            currentSquare.removePawn();
            startSquare.addPawn(this);
            currentSquare = startSquare;
        }
    }

    public void moveForward(int steps, Board board){

        if (currentSquare == null) {// there isn't any pawn in that square
            return;
        }

        Square nextSquare = board.getNextSquare(currentSquare, steps);

        if (nextSquare != null && nextSquare.canPawnEnter(nextSquare)) {
            // Αν το επόμενο τετράγωνο υπάρχει και το πιόνι μπορεί να εισέλθει, γίνεται η μετακίνηση
            currentSquare.removePawn();
            nextSquare.addPawn(this);
            currentSquare = nextSquare;

        }
    }

    public Square findStartSquare(int position, PlayerColor color){
         if (color == YELLOW){
             if (position == 1){
                 return squares[5][1];
             } else {
                 return squares[4][1];
             }
         } else {
             if (position == 1){
                 return squares[36][1];
             } else {
                 return squares[37][1];
             }
         }
    }

    /**
     * transformer: gives a certain position to the pawn
     * postcondition: gives a certain position to the pawn
     * @param position of pawn
     */
    public void setPosition(int position){
        this.position = position;
    }

    /**
     * accessor: returns pawn's position
     * postcondition: returns pawn's position
     * @return position
     */

    public int getPosition(){return position;}

    /**
     * transformer: sets color to the pawn from its owner
     * @param color of pawn
     */

    public void setColor(PlayerColor color){ }

    /**
     * accessor: returns pawn's color
     * @return pawn's color
     */
    public PlayerColor getColor(){ return color;}

    /**
     * transformer: sets true if the pawn moves forward otherwise false
     * @param forward movement
     */

    public void setClockwise(boolean forward){ }

    /**
     * accessor: returns the direction of movement
     * @return the direction of movement
     */

    //public boolean getClockwise(){ return;}

    /**
     * transformer: sets true if that pawn is chosen
     * @param choice of pawn
     */

    public void setMyChoice(boolean choice){ }

    /**
     * accessor: returns if that pawn is chosen
     * @return boolean param
     */

    //public boolean isMyChoice(){return;}

    /**
     * transformer: sets whether the pawn is in homesquare
     * @param inSafetyZone whether the pawn is in homesquare
     */

    public void setHasFinished(boolean inSafetyZone){ hasFinished = inSafetyZone;}

    /**
     * accessor: return if the pawn is in home
     * @return true if the pawn is inp home otherwise false
     */

    public boolean getHasFinished(){ return hasFinished ;}

    /**
     * accessor: returns the string of Pawn objectπ
     * @return the string of Pawn object
     */

    public String toString(){ return " ";}

}
