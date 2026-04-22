package org.example.piece;


import org.example.Board;
import org.example.Game;
import org.example.Position;

public class King extends Piece {

    public King(boolean isWhite) {
        super(isWhite);
    }

    public King(boolean isWhite, Position position) {
        super(isWhite, position);
    }

    @Override
    public boolean isValidMove(Position newPosition, Game game) {
        Board board = game.getBoard();
        int dx = Math.abs(newPosition.x() - getX());
        int dy = Math.abs(newPosition.y() - getY());

        // Le roi se déplace d'une case dans n'importe quelle direction
        if (dx > 1 || dy > 1) {
            return false;
        }

        // Vérifier la case cible
        Piece target = board.getPiece(newPosition);
        return target == null || target.isWhite() != isWhite;
    }

    @Override
    public char getSymbol() {
        char c = 'k';
        return isWhite ? c : Character.toUpperCase(c);
    }



    @Override
    public Piece cloner() {
        return new King(this.isWhite, this.position);
    }


}