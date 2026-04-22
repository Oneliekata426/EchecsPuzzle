package org.example.piece;


import org.example.Board;
import org.example.Game;
import org.example.Position;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public abstract class Piece {
    protected boolean isWhite; // true pour blanc, false pour noir
    protected Position position; // position sur l'échiquier (0-7)

    public Piece(boolean isWhite) {
        this.isWhite = isWhite;
    }

    public Piece(boolean isWhite, Position position) {
        this.isWhite = isWhite;
        this.position = position;
    }

    public abstract boolean isValidMove(Position newPosition, Game game);

    public abstract char getSymbol();

    public Set<Position> getPossibleMoves(Game game){
        Board board = game.getBoard();
        Set<Position> moves = new HashSet<>();
        for(int x = 0; x < board.getSizeX(); x++) {
            for(int y = 0; y < board.getSizeY(); y++) {
                Position newPos = new Position(x, y);
                if(isValidMove(newPos, game)) {
                    moves.add(newPos);
                }
            }
        }
        return moves;
    }

    public boolean isWhite() {
        return isWhite;
    }

    public int getX() {
        return position.x();
    }

    public int getY() {
        return position.y();
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public abstract Piece cloner();

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Piece piece = (Piece) o;
        return isWhite == piece.isWhite && Objects.equals(position, piece.position);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isWhite, position);
    }
}
