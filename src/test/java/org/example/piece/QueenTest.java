package org.example.piece;

import org.example.Game;
import org.example.Position;
import org.example.Utils;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QueenTest {

    @Test
    void testValidMove() {
        String boardString = """
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . q . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               """;
        Game game = Utils.gameFromBoardString(boardString);
        Queen piece = new Queen(true, new Position(3, 3));

        // Test pas de mouvement
        assertFalse(piece.isValidMove(new Position(3, 3), game));

        // Test mouvement L
        assertTrue(piece.isValidMove(new Position(3, 4), game));
        assertTrue(piece.isValidMove(new Position(5, 3), game));
        assertTrue(piece.isValidMove(new Position(1, 1), game));
        // Test mouvement (invalide)
        assertFalse(piece.isValidMove(new Position(6, 1), game));
    }

    @Test
    void testValidMove_manger_adversaire() {
        String boardString = """
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . q . . . .
               . . . . Q . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               """;
        Game game = Utils.gameFromBoardString(boardString);
        Queen piece = new Queen(true, new Position(3, 3));

        //Test manger une piece adverse
        assertTrue(piece.isValidMove(new Position(4, 4), game));
    }

    @Test
    void testValidMove_manger_autre() {
        String boardString = """
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . q . . . .
               . . . q . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               """;
        Game game = Utils.gameFromBoardString(boardString);
        Queen piece = new Queen(true, new Position(3, 3));
        //Test manger une piece
        assertFalse(piece.isValidMove(new Position(3, 4), game));
    }

    @Test
    void testPossibleMoves() {
        String boardString = """
               q . Q .
               . . . .
               . . q .
               . . . .
               """;
        Game game = Utils.gameFromBoardString(boardString);
        Queen piece = new Queen(true, new Position(2, 2));

        // Test les mouvements possibles
        assertEquals(10, piece.getPossibleMoves(game).size());
    }

}