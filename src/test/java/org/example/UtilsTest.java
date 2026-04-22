package org.example;

import org.example.piece.King;
import org.example.piece.Pawn;
import org.example.piece.Rook;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class UtilsTest {

    @Test
    void testFileReader() {
        List<String> lines = Utils.fileReader("data.txt");
        assertEquals(1, lines.size());
        assertEquals("test2", lines.getFirst());
    }

    @Test
    void testBoardFromFile() {
        Board board = Utils.boardFromFile("boardTest.txt");
        assertEquals(4, board.getSizeX());
        assertEquals(4, board.getSizeY());
        assertEquals(new Rook(true, new Position(0,0)), board.getPiece(new Position(0,0)));
        assertNotEquals(new Rook(false, new Position(0,0)), board.getPiece(new Position(0,0)));
        assertEquals(new King(false, new Position(1,1)), board.getPiece(new Position(1,1)));
        assertEquals(new Pawn(true, new Position(1,2)), board.getPiece(new Position(1,2)));
        board.printBoard();
    }

    @Test
    void testBoardFromString() {
        String boardString = """
                r . . .
                . K . .
                . p . .
                . . . .
                """;
        Game game = Utils.gameFromBoardString(boardString);
        Board board = game.getBoard();

        assertEquals(4, board.getSizeX());
        assertEquals(4, board.getSizeY());
        assertEquals(new Rook(true, new Position(0,0)), board.getPiece(new Position(0,0)));
        assertNotEquals(new Rook(false, new Position(0,0)), board.getPiece(new Position(0,0)));
        assertEquals(new King(false, new Position(1,1)), board.getPiece(new Position(1,1)));
        assertEquals(new Pawn(true, new Position(1,2)), board.getPiece(new Position(1,2)));
        board.printBoard();
    }
}
