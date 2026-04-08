package model.card;

import model.Pawn.Pawn;
import model.Board.Board;

public class SorryCard extends Card implements SpecialCard{

    public SorryCard(){
        super(" Exchange one of your pawns with an opponent's pawn");
    }

    /**
     * transformer: move the selectable pawn in right position
     * @param pawn
     * @param board
     */
    @Override
    public void movePawn(Pawn pawn, Board board) {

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
