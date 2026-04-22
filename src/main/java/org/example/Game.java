package org.example;

import org.example.piece.King;
import org.example.piece.Pawn;
import org.example.piece.Piece;

import java.util.ArrayList;
import java.util.List;

public class Game {
    private Board board;
    private boolean isWhiteTurn;
    private boolean isGameOver;
    private List<Move> moves = new ArrayList<>();

    public Game() {
        this.board = new Board();
        this.isWhiteTurn = true; // Le blanc commence
        this.isGameOver = false;
    }

    public Game(Board board) {
        this.board = board;
        this.isWhiteTurn = true; // Le blanc commence
        this.isGameOver = false;
    }

    private void switchTurn() {
        isWhiteTurn = !isWhiteTurn;
    }

    public Board getBoard() {
        return board;
    }

    public boolean isGameOver() {
        return isGameOver;
    }

    public void makeMove(Position start, Position end) {
        Piece piece = board.getPiece(start);

        // Vérifier que c'est bien la pièce du joueur courant
        if (piece == null){
            throw new RuntimeException("Mouvement invalide : Aucune piece a la position: " + start);
        }

        if(piece.isWhite() != isWhiteTurn) {
            throw new RuntimeException("Mouvement invalide : ce n'est pas votre pièce.");
        }

        if(!piece.isValidMove(end, this)){
            throw new RuntimeException("Mouvement invalide : la pièce ne peut pas se déplacer à cette position.");
        }

        Move move = new Move(piece, end, board.getPiece(end));

        board.movePiece(move);
        moves.add(move);
    }


    public List<List<Move>> findWinningSequences(int depth) {
        if (depth == 0) {
            return isCheckmate(false) ? new ArrayList<>() : null;
        }
        if (isCheckmate(false)) return new ArrayList<>();
        if (isCheckmate(true)) return null;

        List<List<Move>> winningSequences = new ArrayList<>();
        boolean isWhite = isWhiteTurn;

        for (Piece piece : getAllPieces(isWhite)) {
            for (Position pos : piece.getPossibleMoves(this)) {
                Move move = new Move(piece, pos, board.getPiece(pos));
                board.movePiece(move);
                switchTurn();

                List<List<Move>> subSequences = findWinningSequences(depth - 1);
                if (subSequences != null) {
                    if (subSequences.isEmpty()) {
                        List<Move> seq = new ArrayList<>();
                        seq.add(move);
                        winningSequences.add(seq);
                    } else {
                        for (List<Move> seq : subSequences) {
                            seq.addFirst(move);
                            winningSequences.add(new ArrayList<>(seq)); // Copie pour éviter les modifications
                        }
                    }
//                    if (!isWhite) break; // Pour noir, un coup suffit à invalider si pas gagnant
                } else if (!isWhite) {
                    board.undoMove(move);
                    switchTurn();
                    return null; // Noir peut empêcher la victoire
                }

                board.undoMove(move);
                switchTurn();
            }
        }
        return winningSequences.isEmpty() ? null : winningSequences;
    }

    private List<Piece> getAllPieces(boolean isWhite) {
        List<Piece> pieces = new ArrayList<>();
        for (int x = 0; x < board.getSizeX(); x++) {
            for (int y = 0; y < board.getSizeY(); y++) {
                Piece p = board.getPiece(new Position(x, y));
                if (p != null && p.isWhite() == isWhite) {
                    pieces.add(p);
                }
            }
        }
        return pieces;
    }

    private List<Move> getAllMoves(boolean isWhite) {
        List<Move> moves = new ArrayList<>();
        List<Piece> pieces = getAllPieces(isWhite);
        for (Piece piece : pieces) {
            for (Position pos : piece.getPossibleMoves(this)) {
                moves.add(new Move(piece, pos, board.getPiece(pos)));
            }
        }

        return  moves;
    }

    public Etat getGameState(boolean isWhiteKing) {
        boolean isCheck = isKingCheck(isWhiteKing);

        if(isCheck){
            return areAllMovesBad(isWhiteKing) ? Etat.CHECKMATE : Etat.CHECK;
        }else{
            return areAllMovesBad(isWhiteKing) ? Etat.STALEMATE : Etat.ONGOING;
        }
    }


    public boolean isKingCheck(boolean isWhiteKing) {
        Position kingPos = null;
        for (int x = 0; x < board.getSizeX(); x++) {
            for (int y = 0; y < board.getSizeY(); y++) {
                Piece p = board.getPiece(new Position(x, y));
                if (p instanceof King && p.isWhite() == isWhiteKing) {
                    kingPos = new Position(x, y);
                    break;
                }
            }
            if (kingPos != null) break;
        }
        if (kingPos == null) return false; // Pas de roi trouvé, pas de check

        // Vérifier si une pièce adverse peut attaquer le roi
        for (int x = 0; x < board.getSizeX(); x++) {
            for (int y = 0; y < board.getSizeY(); y++) {
                Piece p = board.getPiece(new Position(x, y));
                if (p != null && p.isWhite() != isWhiteKing && p.isValidMove(kingPos, this)) {
                    return true; // Le roi est en échec
                }
            }
        }
        return false; // Le roi n'est pas en échec
    }

    public boolean areAllMovesBad(boolean isWhiteKing){
        List<Move> moves = getAllMoves(isWhiteKing);
        for(Move move : moves){
            board.movePiece(move);
            boolean inCheck = isKingCheck(isWhiteKing);
            board.undoMove(move);
            if (!inCheck) {
                return false;
            }
        }

        return true;
    }

    public boolean isCheckmate(boolean isWhiteKing) {
        if (!isKingCheck(isWhiteKing)) return false; // Pas de check, pas de checkmate
        return areAllMovesBad(isWhiteKing);
    }

    public boolean isStalemate(boolean isWhiteKing) {
        if (isKingCheck(isWhiteKing)) return false; // Un stalemate ne peut pas être en échec
        return areAllMovesBad(isWhiteKing);
    }

    public boolean hasPieceMoved(Piece piece) {
        for (Move move : moves) {
            if (move.getPiece().equals(piece)) {
                return true;
            }
        }
        return false;
    }

    public boolean isLastMove2StepPawnMove(int x){
        if(moves.isEmpty()) return false;
        Move lastMove = moves.getLast();
        Piece piece = lastMove.getPiece();
        if (!(piece instanceof Pawn)) return false;

        int dy = lastMove.getPositionEnd().y() - piece.getY();
        return Math.abs(dy) == 2 && piece.getX() == x;
    }

}