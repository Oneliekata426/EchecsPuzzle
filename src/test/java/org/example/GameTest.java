package org.example;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class GameTest {

    @Test
    void testgetGameState_checkmate() {
        Board board = Utils.boardFromFile("checkmate.txt");
        Game game = new Game(board);
        assertEquals(Etat.CHECKMATE, game.getGameState(true));
    }

    @Test
    void testgetGameState_checkmate2() {
        Board board = Utils.boardFromFile("checkmate2.txt");
        Game game = new Game(board);
        assertEquals(Etat.CHECKMATE, game.getGameState(true));
    }

    @Test
    void testgetGameState_stalemate() {
        Board board = Utils.boardFromFile("stalemate.txt");
        Game game = new Game(board);
        assertEquals(Etat.STALEMATE, game.getGameState(true));
    }

    @Test
    void testgetGameState_check() {
        Board board = Utils.boardFromFile("check.txt");
        Game game = new Game(board);
        assertEquals(Etat.CHECK, game.getGameState(true));
    }

    @Test
    void testgetGameState_ongoing() {
        Board board = Utils.boardFromFile("ongoing.txt");
        Game game = new Game(board);
        assertEquals(Etat.ONGOING, game.getGameState(true));
    }
}
