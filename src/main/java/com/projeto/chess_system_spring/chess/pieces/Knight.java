package com.projeto.chess_system_spring.chess.pieces;

import com.projeto.chess_system_spring.boardgame.Board;
import com.projeto.chess_system_spring.chess.ChessPiece;
import com.projeto.chess_system_spring.chess.enums.Color;

public class Knight extends ChessPiece {

    public Knight(Board board, Color color) {
        super(board, color);
    }

    @Override
    public String toString() {
        return "N";
    }

    @Override
    public boolean[][] possibleMoves() {
        boolean[][] matriz = new boolean[getBoard().getRows()][getBoard().getColumns()];

        markStepMoves(matriz, -1, -2);
        markStepMoves(matriz, -1, 2);
        markStepMoves(matriz, -2, 1);
        markStepMoves(matriz, -2, -1);
        markStepMoves(matriz, 1, 2);
        markStepMoves(matriz, 1, -2);
        markStepMoves(matriz, 2, -1);
        markStepMoves(matriz, 2, 1);

        return matriz;
    }
}
