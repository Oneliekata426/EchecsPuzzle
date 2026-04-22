package org.example.piece;

import org.example.Board;
import org.example.Game;
import org.example.Position;
import org.example.Utils;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PawnTest {

    @Test
    void testValidMoveWhite() {
        String boardString = """
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . p . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               """;
        Game game = Utils.gameFromBoardString(boardString);
        Pawn piece = new Pawn(true, new Position(3, 3));

        // Test pas de mouvement
        assertFalse(piece.isValidMove(new Position(3, 3), game));

        assertFalse(piece.isValidMove(new Position(3, 4), game));
        assertTrue(piece.isValidMove(new Position(3, 2), game));
        assertFalse(piece.isValidMove(new Position(3, 1), game));
        assertFalse(piece.isValidMove(new Position(2, 3), game));
        assertFalse(piece.isValidMove(new Position(4, 3), game));
        assertFalse(piece.isValidMove(new Position(2, 2), game));
    }

    @Test
    void testValidMoveWhite_obstacle() {
        String boardString = """
               . . . . . . . .
               . . . . . . . .
               . . . P . . . .
               . . . p . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               """;
        Game game = Utils.gameFromBoardString(boardString);
        Pawn piece = new Pawn(true, new Position(3, 3));


        // Test obstacle
        assertFalse(piece.isValidMove(new Position(3, 2), game));
    }

    @Test
    void testValidMoveWhite_manger_adverse() {
        String boardString = """
               . . . . . . . .
               . . . . . . . .
               . . P . . . . .
               . . . p . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               """;
        Game game = Utils.gameFromBoardString(boardString);
        Pawn piece = new Pawn(true, new Position(3, 3));


        //Test manger une piece adverse
        assertTrue(piece.isValidMove(new Position(2, 2), game));
    }

    @Test
    void testValidMoveWhite_manger_coequipier() {
        String boardString = """
               . . . . . . . .
               . . . . . . . .
               . . . . p . . .
               . . . p . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               """;
        Game game = Utils.gameFromBoardString(boardString);
        Pawn piece = new Pawn(true, new Position(3, 3));
        //Test manger une piece
        assertFalse(piece.isValidMove(new Position(4, 2), game));
    }

    @Test
    void testValidMoveBlack() {
        String boardString = """
               . . . . . . . .
               . . P . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               """;
        Game game = Utils.gameFromBoardString(boardString);
        Pawn piece = new Pawn(false, new Position(2, 1));

        // Test pas de mouvement
        assertFalse(piece.isValidMove(new Position(2, 1), game));

        assertTrue(piece.isValidMove(new Position(2, 2), game));
        assertFalse(piece.isValidMove(new Position(2, 0), game));
        assertTrue(piece.isValidMove(new Position(2, 3), game));
        assertFalse(piece.isValidMove(new Position(1, 1), game));
        assertFalse(piece.isValidMove(new Position(3, 1), game));
        assertFalse(piece.isValidMove(new Position(1, 3), game));
    }

    @Test
    void testPossibleMoves() {
        String boardString = """
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . P . . . . .
               . . . p . . . .
               . . . . . . . .
               """;
        Game game = Utils.gameFromBoardString(boardString);
        Pawn piece = new Pawn(true, new Position(3, 6));

        // Test les mouvements possibles
        assertEquals(3, piece.getPossibleMoves(game).size());
    }

    @Test
    void testPossibleMoves4Par4() {
        String boardString = """
               . . . .
               . P . .
               . . p .
               . . . .
               """;
        Game game = Utils.gameFromBoardString(boardString);
        Pawn piece = new Pawn(true, new Position(2, 2));

        // Test les mouvements possibles
        assertEquals(2, piece.getPossibleMoves(game).size());
    }

}