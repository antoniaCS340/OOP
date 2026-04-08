package model.card;

import model.Board.Board;
import model.Pawn.Pawn;
import model.Square.Square;

public class NumberElevenCard extends Card implements SpecialCard{

    /**
     * constructor: constructs a new card Eleven and initialize the
     * standard of card
     */
    public NumberElevenCard(){
        super("Move 11 spaces forward or switch one of your pawns");
    }

    /**
     * transformer: move the selectable pawn in right position
     * @param pawn
     * @param board
     */

    @Override
    public void movePawn(Pawn pawn, Board board) {
        if (!pawn.isInStart()){
            pawn.moveForward(11,board);
        }

    }

    /**
     * transformer: sets the pawn in the right position
     * postcondition: the pawn goes to the right square
     * @param pawn
     */
    @Override
    public void specialMove(Pawn pawn) {

    }
}
