package view;

import model.Deck.Deck;
import model.Pawn.Pawn;
import model.Player.Player;
import model.card.Card;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.net.URL;
import java.util.ArrayList;

public class GUI extends JFrame implements MouseListener, ActionListener {

    private Image image;

    private JButton FoldButton = new JButton();

    private JButton newGame, Exit, PickCard;

    private JDesktopPane tablo;

    private JTextField field1;

    private ArrayList<Player> players = new ArrayList<>();

    private ArrayList<Pawn> pawns;

    private int playerTurn;

    private int steps;

    private Card takenCard;

    private Pawn choosenPawn;

    private Deck SorryDeck;

    JLabel pawn;

    JTextArea infobox;
    private ClassLoader cldr;

    private JButton stackCards;

    private panel basic_panel;

    public void updateCard(Card card, int position){
        URL image = cldr.getResource(card.getImage());
        Image image1 = new ImageIcon(image).getImage();
        image1 = image1.getScaledInstance(60,70,java.awt.Image.SCALE_SMOOTH);
        stackCards.setIcon(new ImageIcon(image1));
        basic_panel.repaint();
    }

    public JButton getStackCards(){ return stackCards;}

    /**
     * constructor: creates the game
     * postconditon: starts a new game after initialization
     */
    public GUI(){
        cldr = this.getClass().getClassLoader();
        this.setResizable(false);
        this.setTitle("Sorry!");
        this.setPreferredSize(new Dimension(520, 500));
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

    }

    public void updateInfobox(String message) {
        infobox.setText(message);
        basic_panel.repaint();
    }

    /**
     * accessor: return an array of the pawns that are choosen
     * postcondition:
     * @return ArrayList of the pawns player choose
     */
    public ArrayList<Pawn> getSelectedPawns(){
        return pawns;
    }

    /**
     * transformer: called when it is turn of the other player to draw a card
     * postcondition: change the turn of players
     */
    public void changeTurn(){

    }

    /**
     * accessor: returns whose player turn is
     * postcondition: return player's turn
     * @return player's turn
     */

    public int getPlayerTurn(){ return playerTurn;}

    /**
     * accessor: returns the chosen pawn
     * @return Pawn
     */

    public Pawn getChoosenPawn(){ return choosenPawn;}

    /**
     * transformer: called whenever the player take another card by draw
     * postcondition: called whenever the player take another card by draw
     * @param e the event to be processed
     */

    @Override
    public void actionPerformed(ActionEvent e) {

    }
    /**
     * transformer: called whenever the mouse clicked
     * @param e the event to be processed
     */
    @Override
    public void mouseClicked(MouseEvent e) {

    }

    /**
     * transformer: called whenever the mouse pressed
     * postCondition: called whenever the mouse pressed
     * @param e the event to be processed
     */

    @Override
    public void mousePressed(MouseEvent e) {

    }

    /**
     * transformer: called whenever the mouse released
     * postcondition: called whenever the mouse released
     * @param e the event to be processed
     */

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    /**
     * transformer: called whenever the mouse entered
     * postcondition: called whenever the mouse entered
     * @param e the event to be processed
     */

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    /**
     * transformer: called whenever the mouse exited
     * postcondition: called whenever the mouse entered
     * @param e the event to be processed
     */

    @Override
    public void mouseExited(MouseEvent e) {

    }

}
