package org.example.piece;

import org.example.Board;
import org.example.Game;
import org.example.Position;
import org.example.Utils;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RookTest {

    @Test
    void testValidMove() {
        String boardString = """
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . r . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               """;
        Game game = Utils.gameFromBoardString(boardString);
        Rook piece = new Rook(true, new Position(3, 3));

        // Test pas de mouvement
        assertFalse(piece.isValidMove(new Position(3, 3), game));

        // Test mouvement vertical
        assertTrue(piece.isValidMove(new Position(3, 5), game));
        // Test mouvement horizontal
        assertTrue(piece.isValidMove(new Position(5, 3), game));
        // Test mouvement diagonal (invalide)
        assertFalse(piece.isValidMove(new Position(5, 5), game));
    }

    @Test
    void testValidMove_obstacle() {
        String boardString = """
               . . . . . . . .
               . . . R . . . .
               . . . . . . . .
               . . . r . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               """;
        Game game = Utils.gameFromBoardString(boardString);
        Rook piece = new Rook(true, new Position(3, 3));

        // Test obstacle
        assertFalse(piece.isValidMove(new Position(3, 0), game));
    }

    @Test
    void testValidMove_manger_adversaire() {
        String boardString = """
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               R . . r . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               """;
        Game game = Utils.gameFromBoardString(boardString);
        Rook piece = new Rook(true, new Position(3, 3));

        //Test manger une piece adverse
        assertTrue(piece.isValidMove(new Position(0, 3), game));
    }

    @Test
    void testValidMove_manger_autre() {
        String boardString = """
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               r . . r . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               """;
        Game game = Utils.gameFromBoardString(boardString);
        Rook piece = new Rook(true, new Position(3, 3));

        //Test manger une piece
        assertFalse(piece.isValidMove(new Position(0, 3), game));
    }

    @Test
    void testPossibleMoves() {
        String boardString = """
               . . r .
               . . . .
               . R r .
               . . . .
               """;
        Game game = Utils.gameFromBoardString(boardString);
        Rook piece = new Rook(true, new Position(2, 2));

        // Test les mouvements possibles
        assertEquals(4, piece.getPossibleMoves(game).size());
    }

}