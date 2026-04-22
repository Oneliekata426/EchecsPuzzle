package org.example;

import org.example.piece.Piece;

public class Move {
    private final Piece piece; // Pièce qui effectue le mouvement
    private final Position positionEnd;
    private Boolean premierMouvement; // Indique si c'est le premier mouvement de la pièce
    private Piece capturedPiece; // Pièce capturée (null si pas de capture)

    public Move(Piece piece, Position positionEnd) {
        this.piece = piece;
        this.positionEnd = positionEnd;
        this.premierMouvement = null;
        this.capturedPiece = null;
    }

    public Move(Piece piece, Position positionEnd, boolean premierMouvement) {
        this.piece = piece;
        this.positionEnd = positionEnd;
        this.premierMouvement = premierMouvement;
        this.capturedPiece = null;
    }

    public Move(Piece piece, Position positionEnd, Piece capturedPiece) {
        this.piece = piece;
        this.positionEnd = positionEnd;
        this.premierMouvement = null;
        this.capturedPiece = capturedPiece;
    }

    public Move(Piece piece, Position positionEnd, boolean premierMouvement, Piece capturedPiece) {
        this.piece = piece;
        this.positionEnd = positionEnd;
        this.premierMouvement = premierMouvement;
        this.capturedPiece = capturedPiece;
    }

    public Piece getPiece() {
        return piece;
    }

    public Position getPositionEnd() {
        return positionEnd;
    }

    public Piece getCapturedPiece() {
        return capturedPiece;
    }

    @Override
    public String toString() {
        return "Move{" + (piece.isWhite() ? "White " : "Black ")
                + piece.getClass().getSimpleName()+ "(" + piece.getX() + "," + piece.getY() + ")" +
                 " -> (" + positionEnd.x() + "," + positionEnd.y() + ")" +
                 (capturedPiece != null ? ", capture=" + capturedPiece.getClass().getSimpleName() : "") +
                 '}';
    }

    public String toString(Board board) {
        return "Move{" + (piece.isWhite() ? "White " : "Black ")
                + piece.getClass().getSimpleName()+ " " + (char)('a' + piece.getX()) + (board.getSizeY() - piece.getY()) +
                " -> " + (char)('a' + positionEnd.x()) + (board.getSizeY() - positionEnd.y()) +
                (capturedPiece != null ? " ! " + capturedPiece.getClass().getSimpleName() : "") +
                '}';
    }
}