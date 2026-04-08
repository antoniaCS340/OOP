package model.card;

import model.Board.Board;
import model.Pawn.Pawn;
import model.Square.Square;

public class SimpleNumberCard extends Card{
    private int number;

    /**
     * constructor: constructs a new Simple Number card (3 ,5 , 8, 12) and initialize the
     * standard of card
     */

    public SimpleNumberCard(int moves, String description){
        super(description);
        //this.setMoves(moves);
        this.number = moves;
    }

    /**
     * transformer: move the selectable pawn in right position
     * @param pawn
     * @param board
     */

    @Override
    public void movePawn(Pawn pawn, Board board) {
        if (!pawn.isInStart()){
            pawn.moveForward(number,board);
        }

    }
}
