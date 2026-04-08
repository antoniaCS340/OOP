package model.card;

import model.Board.Board;
import model.Pawn.Pawn;
import model.Square.Square;

public class NumberTenCard extends Card implements SpecialCard{

    /**
     * constructor: constructs a new card Ten and initialize the
     * standard of card
     */
    public NumberTenCard() {
        super("Move your pawn 10 spaces forward or 1 backward");
    }

    /**
     * transformer: move the selectable pawn in right position
     * @param pawn
     * @param board
     */

    @Override
    public void movePawn(Pawn pawn, Board board) {
        if (!pawn.isInStart()){
            pawn.moveForward(10,board);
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
