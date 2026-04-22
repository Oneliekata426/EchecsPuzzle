package org.example;

import org.example.piece.Rook;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MoveTest {

    @Test
    void testPrint() {
        Move move = new Move(new Rook(true, new Position(0, 0)), new Position(0, 5));
        assertEquals("Move{White Rook(0,0) -> (0,5)}", move.toString());
        Move move2 = new Move(move.getPiece(), move.getPositionEnd(), new Rook(false, new Position(0, 5)));
        assertEquals("Move{White Rook(0,0) -> (0,5), capture=Rook}", move2.toString());
        assertEquals("Move{White Rook a8 -> a3 ! Rook}", move2.toString(new Board()));
    }


}