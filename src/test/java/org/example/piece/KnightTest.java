package org.example.piece;

import org.example.Game;
import org.example.Position;
import org.example.Utils;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KnightTest {

    @Test
    void testValidMove() {
        String boardString = """
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . n . . . .
               . n . . . N . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               """;
        Game game = Utils.gameFromBoardString(boardString);
        Knight piece = new Knight(true, new Position(3, 3));

        // Test pas de mouvement
        assertFalse(piece.isValidMove(new Position(3, 3), game));

        // Test mouvement L
        assertTrue(piece.isValidMove(new Position(5, 2), game));
        assertTrue(piece.isValidMove(new Position(1, 2), game));
        assertTrue(piece.isValidMove(new Position(4, 5), game));
        assertTrue(piece.isValidMove(new Position(2, 5), game));
        assertTrue(piece.isValidMove(new Position(4, 1), game));
        assertTrue(piece.isValidMove(new Position(2, 1), game));
        // Test mouvement horizontal (invalide)
        assertFalse(piece.isValidMove(new Position(5, 3), game));
        // Test mouvement diagonal (invalide)
        assertFalse(piece.isValidMove(new Position(5, 5), game));

        //Test manger une piece adverse
        assertTrue(piece.isValidMove(new Position(5, 4), game));
        //Test manger une piece
        assertFalse(piece.isValidMove(new Position(1, 4), game));
    }

    @Test
    void testPossibleMoves() {
        String boardString = """
               . n . .
               N . . .
               . . n .
               . . . .
               """;
        Game game = Utils.gameFromBoardString(boardString);
        /*

         */
        Knight piece = new Knight(true, new Position(2, 2));

        // Test les mouvements possibles
        assertEquals(3, piece.getPossibleMoves(game).size());
    }

}