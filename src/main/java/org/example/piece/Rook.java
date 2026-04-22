package org.example.piece;


import org.example.Board;
import org.example.Game;
import org.example.Position;

public class Rook extends Piece {

    public Rook(boolean isWhite) {
        super(isWhite);
    }

    public Rook(boolean isWhite, Position position) {
        super(isWhite, position);
    }

    @Override
    public boolean isValidMove(Position newPosition, Game game) {
        Board board = game.getBoard();
        if(this.position.equals(newPosition)) return false; // Pas de mouvement

        // Mouvement horizontal ou vertical, sans obstacles
        if (newPosition.x() != getX() && newPosition.y() != getY()) return false; // Pas diagonal
        if (newPosition.x() == getX()) { // Mouvement vertical
            int step = (newPosition.y() > getY()) ? 1 : -1;
            for (int i = getY() + step; i != newPosition.y() && i >= 0 && i < board.getSizeY(); i += step) {
                if (board.getPiece(new Position(getX(), i)) != null) return false;
            }
        } else { // Mouvement horizontal
            int step = (newPosition.x() > getX()) ? 1 : -1;
            for (int i = getX() + step; i != newPosition.x() && i >= 0 && i < board.getSizeX(); i += step) {
                if (board.getPiece(new Position(i, getY())) != null) return false;
            }
        }
        Piece target = board.getPiece(new Position(newPosition.x(), newPosition.y()));
        return target == null || target.isWhite() != isWhite;
    }

    @Override
    public char getSymbol() {
        char c = 'r';
        return isWhite ? c : Character.toUpperCase(c);
    }

    @Override
    public Piece cloner() {
        return new Rook(this.isWhite, this.position);
    }


}