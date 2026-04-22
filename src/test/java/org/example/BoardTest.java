package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BoardTest {

    @Test
    void taille(){
        int x = 8;
        int y = 9;
        Board board = new Board(x, y);
        assertEquals(x, board.getSizeX());
        assertEquals(y, board.getSizeY());
    }

}