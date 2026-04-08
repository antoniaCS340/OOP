package controller;

import model.Deck.Deck;
import model.Player.Player;
import model.card.PlayerColor;
import view.GUI;

import javax.swing.*;

public class Controller extends JFrame {

    private int numPlayer;

    GUI view;
    Player player1, player2;

    Deck mainDeck;

    public void initialize(){
        player1 = new Player(PlayerColor.YELLOW,"Antonia");
        player2 = new Player(PlayerColor.RED,"Agapi");
        view = new GUI();
        //mainDeck = new Deck();
        //mainDeck.initDeck();
        view.setVisible(true);
        //setListeners();
        view.updateInfobox("Start Game, Play Any Card! Available Cards:");
    }

    public static void main(String[] arg){

        Controller c = new Controller();
        c.initialize();
    }



    /**
     * constructor: sets the game ready to start
     * postcondition: initialization of the game
     */
    public Controller(){

        super("Sorry Board");
    }

    /**
     * accessor: returns the number of players
     * postcondition: returns the number of players
     * @return the number of players
     */

    public int getNumPlayer(){ return numPlayer;}

    /**
     * transformer: starts a new game initialize everything
     * postcondition: starts a new game initialize everything
     */
    public void startNewGame(){

    }
}
