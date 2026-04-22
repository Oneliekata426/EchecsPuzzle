package org.example.piece;

import org.example.Game;
import org.example.Position;
import org.example.Utils;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KingTest {

    @Test
    void testValidMove() {
        String boardString = """
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . k . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               """;
        Game game = Utils.gameFromBoardString(boardString);
        King piece = new King(true, new Position(3, 3));

        // Test pas de mouvement
        assertFalse(piece.isValidMove(new Position(3, 3), game));

        // Test mouvement L
        assertTrue(piece.isValidMove(new Position(3, 4), game));
        assertTrue(piece.isValidMove(new Position(4, 3), game));
        assertTrue(piece.isValidMove(new Position(2, 2), game));
        // Test mouvement (invalide)
        assertFalse(piece.isValidMove(new Position(1, 1), game));
        assertFalse(piece.isValidMove(new Position(6, 1), game));
    }

    @Test
    void testValidMove_2() {
        String boardString = """
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . k . . . .
               . . . . K . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               """;
        Game game = Utils.gameFromBoardString(boardString);
        King piece = new King(true, new Position(3, 3));

        //Test manger une piece adverse
        assertTrue(piece.isValidMove(new Position(4, 4), game));
    }

    @Test
    void testValidMove_3() {
        String boardString = """
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . k . . . .
               . . . k . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               """;
        Game game = Utils.gameFromBoardString(boardString);
        King piece = new King(true, new Position(3, 3));

        //Test manger une piece
        assertFalse(piece.isValidMove(new Position(3, 4), game));
    }

    @Test
    void testPossibleMoves() {
        String boardString = """
               . . . .
               . k K .
               . . k .
               . . . .
               """;
        Game game = Utils.gameFromBoardString(boardString);
        King piece = new King(true, new Position(2, 2));

        // Test les mouvements possibles
        assertEquals(7, piece.getPossibleMoves(game).size());
    }

    @Test
    void testPetitRoqueBlanc() {
        String boardString = """
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . p p p . .
               . . . p k . . r
               """;
        Game game = Utils.gameFromBoardString(boardString);
        King piece = new King(true, new Position(4, 7));

        // Test les mouvements possibles
        assertEquals(2, piece.getPossibleMoves(game).size());
    }

    @Test
    void testGrandRoqueBlanc() {
        String boardString = """
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . . . . . .
               . . . p p p . .
               r . . . k p . .
               """;
        Game game = Utils.gameFromBoardString(boardString);
        King piece = new King(true, new Position(4, 7));

        // Test les mouvements possibles
        assertEquals(2, piece.getPossibleMoves(game).size());
    }



}