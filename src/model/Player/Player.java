package model.Player;

import model.Board.Board;
import model.Pawn.Pawn;
import model.Square.EndSlideSquare;
import model.Square.HomeSquare;
import model.Square.StartSquare;
import model.card.PlayerColor;

import java.util.ArrayList;

public class Player {

    private PlayerColor color;
    private String name;
    private ArrayList<Pawn> pawns;

    private Pawn pawn1, pawn2;

    private int position;

    private boolean myTurn;

    /**
     * constructor: initialize a new Player with their characteristics
     * @param color
     * @param name
     */

    public Player(PlayerColor color, String name){

        this.color = color;
        this.name = name;
        this.myTurn = false;

        this.pawn1 = new Pawn(1,color);
        this.pawn2 = new Pawn(2,color);
    }

    /**
     * transformer: sets the name of player
     * @param name of player
     */

    public void setName(String name){ this.name = name;}

    /**
     * accessor: returns the name of player
     * @return the name of player
     */

    public String getName(){ return name;}

    /**
     * transformer: sets the color of player
     * postcondition: sets the color of player
     * @param color of player
     */
    public void setColor(PlayerColor color){ this.color = color;}

    /**
     * accessor: returns player's color
     * postcondition: returns player's color
     * @return PlayerColor color
     */
    public PlayerColor getColor(){ return color;}

    /**
     * transformer: sets player's turn
     * postcondition: sets player's turn
     * @param isMyTurn player's turn
     */

    public void setMyTurn(boolean isMyTurn){ myTurn = isMyTurn;}

    /**
     * accessor: returns true if player's turn is otherwise false
     * postcondition: returns true if player's turn is
     * @return boolean
     */

    public boolean getMyTurn(){ return myTurn;}

    /**
     * accessor: returns information about player's situation
     * postcondition: returns information about player's situation
     * @return a string
     */
    public String toString(){
        return " ";
    }
}
