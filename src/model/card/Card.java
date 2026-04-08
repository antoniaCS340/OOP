package model.card;

import model.Board.Board;
import model.Pawn.Pawn;
import model.Square.Square;

public abstract class Card {

    private boolean played;

    private String description;

    private int moves;

    private String image;

    public Card(String description){
        this.played = false;
        this.description = description;
    }

    public void setImage(String image){ this.image = image;}
    public String getImage(){ return image;}

    /**
     * accessor: returns if that card is taken
     * @return boolean
     */
    public boolean getPlayed(){ return played;}

    /**
     * transformer: sets true if that card has been drawn
     * @param  played boolean
     */

    public void setPlayed(boolean played){ this.played = played;}

    /**
     * accessor: returns the description of card
     * postcondition: returns the rules how to use hat card
     * @return description
     */

    public String getDescription(){ return description;}

    /**
     * transformer: sets the description of card
     * postcondition: provide the rules of each card
     * @param description string
     */

    public void setDescription(String description){ this.description = description;}

    /**
     * transformer: set how many steps allowed from card to pawn
     * postcondition: how many steps allowed
     * @param value
     */
    public void setMoves(int value){ moves = value;}

    /**
     * accessor: returns pawn's steps
     * postcondition: pawn's steps has been returned
     * @return pawn's steps
     */
    public int getMoves() { return moves;}

    /**
     * accessor: return information about Card object
     * @return a string
     */
    public String toString(){
        return " ";
    }

    /**
     * transformer: move the selectable pawn in right position
     * @param pawn
     * @param board
     */
    public abstract void movePawn(Pawn pawn, Board board);
}
