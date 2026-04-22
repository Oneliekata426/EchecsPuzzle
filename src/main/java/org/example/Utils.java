package org.example;

import org.example.piece.*;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Utils {

    public static List<String> fileReader(String fileName){
        List<String> lines = new ArrayList<>();
        InputStream inputStream = Utils.class.getClassLoader().getResourceAsStream(fileName);


        if (inputStream == null) {
            System.out.println("Le fichier " + fileName + " n'a pas été trouvé dans les ressources.");
            return lines;
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {

            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
                lines.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return lines;
    }

    public static Board boardFromFile(String filename){
        List<String> lines = fileReader(filename);
        return boardFromListString(lines);
    }

    public static Board boardFromString(String boardString){
        String[] linesArray = boardString.split("\n");
        List<String> lines = Arrays.stream(linesArray).map(s -> s.replace(" ", "")).toList();
        return boardFromListString(lines);
    }

    public static Game gameFromBoardString(String boardString){
        Board board = boardFromString(boardString);
        return new Game(board);
    }

    private static Board boardFromListString(List<String> lines){
        int sizeX = lines.getFirst().length();
        int sizeY = lines.size();

        Board board = new Board(sizeX, sizeY);

        for (int y = 0; y < sizeY; y++) {
            String line = lines.get(y);
            String lineLowerCase = line.toLowerCase();
            for (int x = 0; x < sizeX; x++) {
                char c = lineLowerCase.charAt(x);

                Position position = new Position(x, y);
                switch (c) {
                    case 'b' -> board.setPiece(new Bishop(isWhite(line.charAt(x)), position));
                    case 'k' -> board.setPiece(new King(isWhite(line.charAt(x)), position));
                    case 'n' -> board.setPiece(new Knight(isWhite(line.charAt(x)), position));
                    case 'p' -> board.setPiece(new Pawn(isWhite(line.charAt(x)), position));
                    case 'q' -> board.setPiece(new Queen(isWhite(line.charAt(x)), position));
                    case 'r' -> board.setPiece(new Rook(isWhite(line.charAt(x)), position));
                }
            }
        }
        return board;
    }

    public static boolean isWhite(char c) {
        return !Character.isUpperCase(c);
    }
}
