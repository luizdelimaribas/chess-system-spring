package com.projeto.chess_system_spring.config;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import com.projeto.chess_system_spring.boardgame.Position;
import com.projeto.chess_system_spring.chess.ChessMatch;
import com.projeto.chess_system_spring.chess.ChessPiece;
import com.projeto.chess_system_spring.chess.ChessPosition;
import com.projeto.chess_system_spring.chess.enums.Color;
import com.projeto.chess_system_spring.chess.exception.ChessException;

@Configuration
@Profile("test")
public class TestConfig implements CommandLineRunner {

    // Códigos de cores ANSI suportados pelo terminal do VS Code
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_WHITE = "\u001B[37m";
    public static final String ANSI_YELLOW = "\u001B[33m";

    public static final String ANSI_BLUE_BACKGROUND = "\u001B[44m";

    @Override
    public void run(String... args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== TESTANDO CAMADA BOARDGAME ===");

        Position pos = new Position(3, 5);
        System.out.println("Posicao inicial: " + pos);

        pos.setValues(0, 0);
        System.out.println("Posicao atualizada: " + pos);

        System.out.println("=================================");

        ChessMatch chessMatch = new ChessMatch();
        List<ChessPiece> captured = new ArrayList<>();

        while (!chessMatch.getCheckMate()) {

            try {
                clearScreen();

                System.out.println("=== TESTANDO CHESS MATCH ===");

                printMatch(chessMatch, captured);

                System.out.println();
                System.out.println("Source: ");
                ChessPosition source = readChessPosition(sc);

                clearScreen();
                boolean[][] possibleMoves = chessMatch.possibleMoves(source);
                printPossibleMoves(chessMatch.getPieces(), possibleMoves);

                System.out.println();
                System.out.println("Target: ");
                ChessPosition target = readChessPosition(sc);

                ChessPiece capturedPiece = chessMatch.performChessMove(source, target);
                if (capturedPiece != null) {
                    captured.add(capturedPiece);
                    System.out.println("Captured piece: ");
                    printCapturedPiece(capturedPiece, capturedPiece.getColor());
                    System.out.println();
                    sc.nextLine();
                }

                if (chessMatch.getPromoted() != null) {
                    System.out.println("Enter piece for promotion (B/Q/R/N): ");
                    String type = sc.nextLine();
                    chessMatch.replacePromotedPiece(type);
                }

            } catch (ChessException | InputMismatchException e) {
                System.out.println("Error: " + e.getMessage());
                sc.nextLine();
            }
        }

        clearScreen();
        printMatch(chessMatch, captured);

    }

    private ChessPosition readChessPosition(Scanner sc) {
        try {
            String s = sc.nextLine();
            char column = s.charAt(0);
            int row = Integer.parseInt(s.substring(1));
            return new ChessPosition(column, row);
        } catch (RuntimeException e) {
            throw new InputMismatchException("Error reading ChessPosition. Valid values are from a1 to h8.");
        }
    }

    private void printMatch(ChessMatch chessMatch, List<ChessPiece> captured) {
        printBoard(chessMatch.getPieces());
        System.out.println();
        printCapturedPiece(captured);
        System.out.println();
        System.out.println("Turn: " + chessMatch.getTurn());

        if (!chessMatch.getCheckMate()) {
            Color player = chessMatch.getCurrentPlayer();
            String ansiColor = (player == Color.WHITE) ? ANSI_WHITE : ANSI_YELLOW;
            System.out.println("Waiting player: " + ansiColor + player + ANSI_RESET);

            if (chessMatch.getCheck()) {
                System.out.println("CHECK!");
            }
        } else {
            System.out.println("CHECKMATE!");
            System.out.println("Winner: " + chessMatch.getCurrentPlayer());
        }

    }

    private void printBoard(ChessPiece[][] pieces) {
        for (int row = 0; row < pieces.length; row++) {
            System.out.print((8 - row) + " ");
            for (int column = 0; column < pieces.length; column++) {
                printPiece(pieces[row][column], false);
            }
            System.out.println();
        }
        System.out.println("  a b c d e f g h");
        System.out.println("============================");
    }

    private void printPossibleMoves(ChessPiece[][] pieces, boolean[][] possibleMoves) {
        for (int row = 0; row < pieces.length; row++) {
            System.out.print((8 - row) + " ");
            for (int column = 0; column < pieces.length; column++) {
                printPiece(pieces[row][column], possibleMoves[row][column]);
            }
            System.out.println();
        }
        System.out.println("  a b c d e f g h");
        System.out.println("============================");
    }

    private void printPiece(ChessPiece piece, boolean background) {
        if (background) {
            System.out.print(ANSI_BLUE_BACKGROUND);
        }
        if (piece == null) {
            System.out.print("-" + ANSI_RESET);
        } else {
            if (piece.getColor() == Color.WHITE) {
                System.out.print(ANSI_WHITE + piece + ANSI_RESET);
            } else {
                System.out.print(ANSI_YELLOW + piece + ANSI_RESET);
            }
        }
        System.out.print(" ");
    }

    private void printCapturedPiece(ChessPiece piece, Color color) {
        String pieceName = piece.getClass().getSimpleName();
        String ansiColor;
        if (color == Color.BLACK) {
            ansiColor = ANSI_YELLOW;
        } else {
            ansiColor = ANSI_WHITE;
        }
        System.out.print(ansiColor + pieceName + " " + color.toString().toUpperCase() + ANSI_RESET);
    }

    private void clearScreen() {
        System.out.print("\033[H\033[2J\033[3J");
        System.out.flush();
    }

    private void printCapturedPiece(List<ChessPiece> captured) {
        List<ChessPiece> white = captured.stream().filter(x -> x.getColor() == Color.WHITE)
                .collect(Collectors.toList());
        List<ChessPiece> black = captured.stream().filter(x -> x.getColor() == Color.BLACK)
                .collect(Collectors.toList());
        System.out.println("Captured pieces:");
        System.out.print("White: ");
        System.out.print(ANSI_WHITE);
        System.out.println(white);
        System.out.println(ANSI_RESET);
        System.out.print("BLACK: ");
        System.out.print(ANSI_YELLOW);
        System.out.println(black);
        System.out.println(ANSI_RESET);
    }

}
