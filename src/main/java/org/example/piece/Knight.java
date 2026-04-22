package org.example.piece;


import org.example.Board;
import org.example.Game;
import org.example.Position;

public class Knight extends Piece {

    public Knight(boolean isWhite) {
        super(isWhite);
    }

    public Knight(boolean isWhite, Position position) {
        super(isWhite, position);
    }

    @Override
    public boolean isValidMove(Position newPosition, Game game) {
        Board board = game.getBoard();
        int dx = Math.abs(newPosition.x() - getX());
        int dy = Math.abs(newPosition.y() - getY());

        // Le cavalier se déplace en "L": deux cases dans une direction et une case dans l'autre
        if (!((dx == 2 && dy == 1) || (dx == 1 && dy == 2))) {
            return false;
        }

        // Vérifier la case cible
        Piece target = board.getPiece(newPosition);
        return target == null || target.isWhite() != isWhite;
    }

    @Override
    public char getSymbol() {
        char c = 'n';
        return isWhite ? c : Character.toUpperCase(c);
    }

    @Override
    public Piece cloner() {
        return new Knight(this.isWhite, this.position);
    }


}