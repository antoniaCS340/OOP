package model.Square;

import model.Player.Player;
import model.card.PlayerColor;

public class SafetyZoneSquare extends Square{

    private Player owner;

    /**
     * constructor: initialize information about square
     * via super
     * @param color
     */
    public SafetyZoneSquare(PlayerColor color) {
        super(color);
    }

    /**
     * transformer: sets the owner of safety zone
     * @param owner
     */
    public void setOwner(Player owner){

    }

    /**
     * accessor: returns the owner of the safety zone
     * @return the owner of the safety zone
     */
    public Player getOwner(){ return owner;}
}
