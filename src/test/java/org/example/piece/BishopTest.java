package org.example.piece;

import org.example.Game;
import org.example.Position;
import org.example.Utils;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BishopTest {

    @Test
    void testValidMove() {
        String boardString = """
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . b . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               """;
        Game game = Utils.gameFromBoardString(boardString);
        Bishop piece = new Bishop(true, new Position(3,3));

        // Test pas de mouvement
        assertFalse(piece.isValidMove(new Position(3, 3), game));

        // Test mouvement vertical (invalide)
        assertFalse(piece.isValidMove(new Position(3, 5), game));
        // Test mouvement horizontal (invalide)
        assertFalse(piece.isValidMove(new Position(5, 3), game));
        // Test mouvement diagonal
        assertTrue(piece.isValidMove(new Position(5, 5), game));
        // Test mouvement autre
        assertFalse(piece.isValidMove(new Position(4, 5), game));
    }

    @Test
    void testValidMove_obstacle() {
        String boardString = """
               . . . . . . . .
               . . . . . B . .
               . . . . . . . .
               . . . b . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               """;
        Game game = Utils.gameFromBoardString(boardString);
        Bishop piece = new Bishop(true, new Position(3,3));

        // Test obstacle
        assertFalse(piece.isValidMove(new Position(6, 0), game));
    }

    @Test
    void testValidMove_manger_adversaire() {
        String boardString = """
               . . . . . . . .
               . . . . . . . .
               . . B . . . . .
               . . . b . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               """;
        Game game = Utils.gameFromBoardString(boardString);
        Bishop piece = new Bishop(true, new Position(3,3));

        //Test manger une piece adverse
        assertTrue(piece.isValidMove(new Position(2, 2), game));
    }

    @Test
    void testValidMove_manger_autre() {
        String boardString = """
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . b . . . .
               . . b . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               """;
        Game game = Utils.gameFromBoardString(boardString);
        Bishop piece = new Bishop(true, new Position(3,3));

        //Test manger une piece
        assertFalse(piece.isValidMove(new Position(2, 4), game));
    }

    @Test
    void testPossibleMoves() {
        String boardString = """
               B . . .
               . . . b
               . . b .
               . . . .
               """;
        Game game = Utils.gameFromBoardString(boardString);
        Bishop piece = new Bishop(true, new Position(2, 2));

        // Test les mouvements possibles
        assertEquals(4, piece.getPossibleMoves(game).size());
    }

}