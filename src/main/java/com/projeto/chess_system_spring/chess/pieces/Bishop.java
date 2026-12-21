package com.projeto.chess_system_spring.chess.pieces;

import com.projeto.chess_system_spring.boardgame.Board;
import com.projeto.chess_system_spring.chess.ChessPiece;
import com.projeto.chess_system_spring.chess.enums.Color;

public class Bishop extends ChessPiece {

    public Bishop(Board board, Color color) {
        super(board, color);
    }

    @Override
    public String toString() {
        return "B";
    }

    @Override
    public boolean[][] possibleMoves() {
        boolean[][] matriz = new boolean[getBoard().getRows()][getBoard().getColumns()];

        markLineMoves(matriz, -1, -1); // nw (noroeste)
        markLineMoves(matriz, -1, 1); // ne (nordeste)
        markLineMoves(matriz, 1, -1); // sw (sudoeste)
        markLineMoves(matriz, 1, 1); // se (sudeste)

        return matriz;
    }
}
