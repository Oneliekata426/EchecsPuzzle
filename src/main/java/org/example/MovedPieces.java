package org.example;

public class MovedPieces {
    private boolean kingMoved = false; // Indique si le roi blanc a bougé
    private boolean leftRookMoved = false; // Indique si la tour blanche gauche a bougé
    private boolean rightRookMoved = false; // Indique si la tour blanche droite

    public boolean hasKingMoved() {
        return kingMoved;
    }

    public boolean hasLeftRookMoved() {
        return leftRookMoved;
    }

    public boolean hasRightRookMoved() {
        return rightRookMoved;
    }

    public void setKingMoved(boolean kingMoved) {
        this.kingMoved = kingMoved;
    }

    public void setLeftRookMoved(boolean leftRookMoved) {
        this.leftRookMoved = leftRookMoved;
    }

    public void setRightRookMoved(boolean rightRookMoved) {
        this.rightRookMoved = rightRookMoved;
    }
}
