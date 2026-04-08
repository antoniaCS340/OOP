package model.card;

import model.Pawn.Pawn;

public interface SpecialCard {

    /**
     * transformer: sets the pawn in the right position
     * postcondition: the pawn goes to the right square
     * @param pawn
     */
    public abstract void specialMove(Pawn pawn);
}
