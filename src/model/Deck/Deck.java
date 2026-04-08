package model.Deck;

import model.Board.Board;
import model.card.*;

import java.util.ArrayList;
import java.util.Collections;

public class Deck {

    private ArrayList<Card> cards = new ArrayList<Card>();

    private Board board;
    /**
     * constructor: creates a new Deck adding all the cards
     */
    public Deck() {

        initDeck();
        shuffle();
        board = new Board();
        board.initializeBoard();
    }

    public void initDeck(){
        Card card;
        for (int i = 0; i < 4; i++) {
            card = new SimpleNumberCard(3, "Move all or one of your pawns 3 spaces forward");
            card.setImage("images/images/card3.png");
            cards.add(card);
            card = new SimpleNumberCard(5, "Move all or one of your pawns 5 spaces forward");
            card.setImage("images/images/card5.png");
            cards.add(card);
            card = new SimpleNumberCard(8, "Move one of your pawns 8 spaces forward or take another card");
            card.setImage("images/images/card8.png");
            cards.add(card);
            card = new SimpleNumberCard(12, "Move one of your pawns 12 spaces forward or take another card");
            card.setImage("images/images/card12.png");
            cards.add(card);
            card = new NumberOneCard();
            card.setMoves(1);
            card.setImage("images/images/card1.png");
            cards.add(card);
            card = new NumberTwoCard();
            card.setMoves(2);
            card.setImage("images/images/card2.png");
            cards.add(card);
            card = new NumberFourCard();
            card.setMoves(4);
            card.setImage("images/images/card4.png");
            cards.add(card);
            card = new NumberSevenCard();
            card.setMoves(7);
            card.setImage("images/images/card7.png");
            cards.add(card);
            card = new NumberTenCard();
            card.setMoves(10);
            card.setImage("images/images/card10.png");
            cards.add(card);
            card = new NumberElevenCard();
            card.setMoves(11);
            card.setImage("images/images/card11.png");
            cards.add(card);
            card = new SorryCard();
            card.setImage("images/images/cardSorry.png");
            cards.add(card);
        }
    }

    public void shuffle() {
        Collections.shuffle(cards);
    }

    /**
     * accessor: choose a card from the deck.
     * @return the first Card from ArrayList of cards.
     */
    public Card getCard()
    {
        if (cards.isEmpty()) {
            initDeck();
            shuffle();
        }
        return cards.remove(0);

    }

    /**
     * accessor: returns the current size of the deck
     * @return size
     */
    public int getSize()
    {
        return cards.size();
    }


    /**
     * transformer: removes a card from the deck
     * @param intCard index which to remove card in the array
     */
    /*public void remove(int intCard )
    {
        cards.remove( intCard );
    }*/
}
