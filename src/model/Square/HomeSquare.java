package model.Square;

import model.Player.Player;
import model.card.PlayerColor;

public class HomeSquare extends Square{

    /**
     * constructor: specify homesquare information via super
     */
    public HomeSquare(PlayerColor color) {
        super(color);

    }

    /**
     * transformer: sets whose player is the home
     * @param owner
     */
    public void setOwner(Player owner){

    }

    /**
     * accessor: returns the home's owner
     * @return owner of home
     */
    //public Player getOwner(){ return owner;}
}
