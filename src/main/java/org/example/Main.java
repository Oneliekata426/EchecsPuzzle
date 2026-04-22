package org.example;


import org.example.piece.Bishop;
import org.example.piece.Rook;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    //todo ajouter prise en passant
    //todo ajouter roque
    //todo changement de piece si pion est arrivé de l'autre coté
    //todo move non valide si le roi est en échec après le move
    //todo check si une couleur est en echec
    //todo
    //todo
    //todo
    static void main(String[] args) {
//        chessGame();
        Utils.fileReader("data.txt");

    }

    static void chessGame(){
        System.out.println("Starting Chess Game...");


        /*
        . B .
        . . .
        r . .
         */
        Game game = new Game(new Board(3,3));
        game.getBoard().setPiece(new Rook(true, new Position(0, 2)));
        game.getBoard().setPiece(new Bishop(false, new Position(1, 0)));

//        Game game = new Game(new Board(2,1));
//        game.getBoard().setPiece(new Rook(true, new Position(0, 0)));
//        game.getBoard().setPiece(new Bishop(false, new Position(1, 0)));

        // Chercher une séquence gagnante en 3 coups pour les blancs
        int nbMoveBlanc = 3;
//        List<Move> winningSequence = game.findWinningSequence(nbMoveBlanc*2-1); // nbMoveBlanc*2-1 pour inclure les coups noirs
//
//        if (winningSequence != null) {
//            System.out.println("Séquence gagnante trouvée :");
//            for (Move move : winningSequence) {
//                System.out.println(move.toString() + " --- " + move.toString(game.getBoard()));
//            }
//        } else {
//            System.out.println("Aucune séquence gagnante trouvée en 3 coups.");
//        }

        long startTime = System.currentTimeMillis();
        List<List<Move>> winningSequences = game.findWinningSequences(nbMoveBlanc*2-1);
        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;
        System.out.println("Durée de la recherche : " + duration + " ms");

        if (winningSequences != null) {
            System.out.println("Séquences gagnantes trouvées :");
            for (List<Move> winningSequence : winningSequences) {
                for (Move move : winningSequence) {
                    System.out.println(move.toString() + " --- " + move.toString(game.getBoard()));
                }
                System.out.println();
            }
        } else {
            System.out.println("Aucune séquence gagnante trouvée en 3 coups.");
        }
    }


}
