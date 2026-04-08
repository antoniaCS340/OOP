package model.card;

import model.Board.Board;
import model.Pawn.Pawn;
import model.Square.Square;

public class NumberFourCard extends Card implements SpecialCard{

    /**
     * constructor: constructs a new card Four and initialize the
     * standard of card
     */
    public NumberFourCard() {
        super("Move your pawn 4 spaces backwards");
    }

    /**
     * transformer: move the selectable pawn in right position
     * @param pawn
     * @param square
     */

    @Override
    public void movePawn(Pawn pawn, Board board) {
        if (!pawn.isInStart()){
            pawn.moveForward(-4,board);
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
