package org.example.piece;


import org.example.Board;
import org.example.Game;
import org.example.Position;

public class Queen extends Piece {

    public Queen(boolean isWhite) {
        super(isWhite);
    }

    public Queen(boolean isWhite, Position position) {
        super(isWhite, position);
    }

    @Override
    public boolean isValidMove(Position newPosition, Game game) {
        Board board = game.getBoard();
        int dx = Math.abs(newPosition.x() - getX());
        int dy = Math.abs(newPosition.y() - getY());

        // La dame se déplace comme une tour ou un fou
        if (dx != dy && dx != 0 && dy != 0) {
            return false;
        }

        // Vérifier le chemin pour des obstacles
        int stepX = Integer.compare(newPosition.x(), getX());
        int stepY = Integer.compare(newPosition.y(), getY());
        int x = getX() + stepX;
        int y = getY() + stepY;

        while (x != newPosition.x() || y != newPosition.y()) {
            if (board.getPiece(new Position(x, y)) != null) {
                return false;
            }
            x += stepX;
            y += stepY;
        }

        // Vérifier la case cible
        Piece target = board.getPiece(newPosition);
        return target == null || target.isWhite() != isWhite;
    }

    @Override
    public char getSymbol() {
        char c = 'q';
        return isWhite ? c : Character.toUpperCase(c);
    }


    @Override
    public Piece cloner() {
        return new Queen(this.isWhite, this.position);
    }


}