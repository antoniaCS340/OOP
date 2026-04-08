package model.card;

import model.Board.Board;
import model.Pawn.Pawn;
import model.Square.Square;

public class NumberSevenCard extends Card implements SpecialCard{

    /**
     * constructor: constructs a new card Seven and initialize the
     * standard of card
     */
    public NumberSevenCard() {
        super("Move one of your pawns 7 spaces forward or");
    }

    /**
     * transformer: move the selectable pawn in right position
     * @param pawn
     * @param board
     */

    @Override
    public void movePawn(Pawn pawn, Board board) {
        if (!pawn.isInStart()){
            pawn.moveForward(7,board);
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
