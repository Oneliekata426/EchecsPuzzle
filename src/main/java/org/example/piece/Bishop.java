package org.example.piece;


import org.example.Board;
import org.example.Game;
import org.example.Position;

public class Bishop extends Piece {

    public Bishop(boolean isWhite) {
        super(isWhite);
    }

    public Bishop(boolean isWhite, Position position) {
        super(isWhite, position);
    }

    @Override
    public boolean isValidMove(Position newPosition, Game game) {
        Board board = game.getBoard();
        // Mouvement diagonal, sans obstacles
        int dx = Math.abs(newPosition.x() - getX());
        int dy = Math.abs(newPosition.y() - getY());
        if (dx != dy || dx == 0) return false; // Pas diagonal ou pas de mouvement

        // Vérifier le chemin pour des obstacles
        int stepX = (newPosition.x() > getX()) ? 1 : -1;
        int stepY = (newPosition.y() > getY()) ? 1 : -1;
        int x = getX() + stepX;
        int y = getY() + stepY;
        while (x != newPosition.x() && y != newPosition.y()) {
            if (board.getPiece(new Position(x, y)) != null) return false;
            x += stepX;
            y += stepY;
        }

        // Vérifier la case cible
        Piece target = board.getPiece(newPosition);
        return target == null || target.isWhite() != isWhite;

    }

    @Override
    public char getSymbol() {
        char c = 'b';
        return isWhite ? c : Character.toUpperCase(c);
    }

    @Override
    public Piece cloner() {
        return new Bishop(this.isWhite, this.position);
    }


}