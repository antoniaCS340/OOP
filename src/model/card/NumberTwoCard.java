package model.card;

import model.Board.Board;
import model.Pawn.Pawn;
import model.Square.Square;

public class NumberTwoCard extends Card implements SpecialCard{

    /**
     * constructor: constructs a new card Two and initialize the
     * standard of card
     */
    public NumberTwoCard() {
        super("Move your pawn from Start or 2 spaces forward");
    }

    /**
     * transformer: move the selectable pawn in right position
     * @param pawn
     * @param board
     */
    @Override
    public void movePawn(Pawn pawn, Board board) {
        if (pawn.isInStart()){
            pawn.moveToStart();
        } else {
            pawn.moveForward(2,board);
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
