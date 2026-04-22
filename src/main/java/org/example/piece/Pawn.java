package org.example.piece;


import org.example.Board;
import org.example.Game;
import org.example.Position;

public class Pawn extends Piece {

    public Pawn(boolean isWhite) {
        super(isWhite);
    }

    public Pawn(boolean isWhite, Position position) {
        super(isWhite, position);
    }

    @Override
    public boolean isValidMove(Position newPosition, Game game) {
        Board board = game.getBoard();
        int dx = newPosition.x() - getX();
        int dy = newPosition.y() - getY();

        // Déterminer la direction du mouvement en fonction de la couleur
        int direction = isWhite ? -1 : 1;

        // Mouvement de base : une case vers l'avant
        if (dx == 0 && dy == direction) {
            return board.getPiece(newPosition) == null;
        }

        if(board.getSizeX() == 8 && board.getSizeY() == 8) {
            // Premier mouvement : deux cases vers l'avant
            if (dx == 0 && dy == 2 * direction && (isWhite ? getY() == 6 : getY() == 1)) {
                Position intermediatePosition = new Position(getX(), getY() + direction);
                return board.getPiece(newPosition) == null && board.getPiece(intermediatePosition) == null;
            }
        }

        // Capture : une case en diagonale vers l'avant
        if (Math.abs(dx) == 1 && dy == direction) {
            Piece target = board.getPiece(newPosition);
            return target != null && target.isWhite() != isWhite;
        }

        // Mouvement invalide
        return false;
    }

    @Override
    public char getSymbol() {
        char c = 'p';
        return isWhite ? c : Character.toUpperCase(c);
    }


    @Override
    public Piece cloner() {
        return new Pawn(this.isWhite, this.position);
    }


}