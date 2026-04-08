package model.Square;

import model.Player.Player;
import model.card.PlayerColor;

public class StartSquare extends Square{

    private Player owner;

    /**
     * constructor: initialize position, owner, color of that square
     * @param color
     */
    public StartSquare(PlayerColor color) {
        super(color);
    }

    /**
     * transformer: sets the owner of square
     * @param owner
     */
    public void setOwner(Player owner){

    }

    /**
     * accessor: returns the owner of the square
     * @return owner of the square
     */
    public Player getOwner(){ return owner;}

}
