package org.example;

import org.example.piece.*;

import java.util.ArrayList;
import java.util.List;

public class Board {
    private Piece[][] board; // Échiquier 8x8
    private MovedPieces whiteMovedPieces = new MovedPieces();
    private MovedPieces blackMovedPieces = new MovedPieces();
    private List<Piece> whiteTakenPieces = new ArrayList<>(); // Pièces blanches capturées
    private List<Piece> blackTakenPieces = new ArrayList<>(); // Pièces noires capturées


    public Board() {
        board = new Piece[8][8];
    }

    public Board(int x, int y) {
        board = new Piece[x][y];
    }

    public int getSizeX() {
        return board.length;
    }

    public int getSizeY() {
        return board[0].length;
    }

    public Piece getPiece(Position position) {
        return board[position.x()][position.y()];
    }

    public void setPiece(Piece piece) {
        setPiece(piece.getPosition(), piece);
    }

    public void setPiece(Position position, Piece piece) {
        Piece clonedPiece = (piece != null) ? piece.cloner() : null;
        if (clonedPiece != null) {
            clonedPiece.setPosition(position);
        }
        board[position.x()][position.y()] = clonedPiece;

    }

    public boolean isValidPosition(int x, int y) {
        return x >= 0 && x < getSizeX() && y >= 0 && y < getSizeY();
    }

    // Méthode pour déplacer une pièce (utilise Move)
    public void movePiece(Move move) {
        setPiece(move.getPiece().getPosition(), null);
        setPiece(move.getPositionEnd(), move.getPiece());
        if(move.getCapturedPiece() != null) {
            if(move.getCapturedPiece().isWhite()) {
                whiteTakenPieces.add(move.getCapturedPiece());
            } else {
                blackTakenPieces.add(move.getCapturedPiece());
            }
        }
    }

    public void undoMove(Move move) {
        // Remettre la pièce à sa position initiale
        setPiece(move.getPiece());
        // Remettre la pièce capturée si elle existait
        setPiece(move.getPositionEnd(), move.getCapturedPiece());
        if(move.getCapturedPiece() != null) {
            if(move.getCapturedPiece().isWhite()) {
                whiteTakenPieces.remove(move.getCapturedPiece());
            } else {
                blackTakenPieces.remove(move.getCapturedPiece());
            }
        }
    }

    public void initBoard() {
        // Initialisation des pièces sur l'échiquier (exemple pour les pions)
        for (int x = 0; x < getSizeX(); x++) {
            setPiece(new Pawn(true, new Position(x, 6))); // Pions blancs
            setPiece(new Pawn(false, new Position(x, 1))); // Pions noirs
        }
        // Ajouter les autres pièces (Tours, Cavaliers, Fous, Reines, Rois) selon les règles du jeu
        setPiece(new Rook(true, new Position(0, 7)));
        setPiece(new Knight(true, new Position(1, 7)));
        setPiece(new Bishop(true, new Position(2, 7)));
        setPiece(new Queen(true, new Position(3, 7)));
        setPiece(new King(true, new Position(4, 7)));
        setPiece(new Bishop(true, new Position(5, 7)));
        setPiece(new Knight(true, new Position(6, 7)));
        setPiece(new Rook(true, new Position(7, 7)));

        setPiece(new Rook(false, new Position(0, 0)));
        setPiece(new Knight(false, new Position(0, 1)));
        setPiece(new Bishop(false, new Position(0, 2)));
        setPiece(new Queen(false, new Position(0, 3)));
        setPiece(new King(false, new Position(0, 4)));
        setPiece(new Bishop(false, new Position(0, 5)));
        setPiece(new Knight(false, new Position(0, 6)));
        setPiece(new Rook(false, new Position(0, 7)));
    }

    public void printBoard() {
        System.out.println("BOARD:");
        for (int y = 0; y < getSizeY(); y++) {
            for (int x = 0; x < getSizeX(); x++) {
                Piece piece = getPiece(new Position(x, y));
                if (piece == null) {
                    System.out.print(". ");
                } else {
                    char symbol = piece.getSymbol();
                    System.out.print(symbol + " ");
                }
            }
            System.out.println();
        }
    }
}