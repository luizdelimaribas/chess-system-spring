package com.projeto.chess_system_spring.chess.pieces;

import com.projeto.chess_system_spring.boardgame.Board;
import com.projeto.chess_system_spring.chess.ChessPiece;
import com.projeto.chess_system_spring.chess.enums.Color;

public class King extends ChessPiece {

    public King(Board board, Color color) {
        super(board, color);
    }

    @Override
    public String toString() {
        return "K";
    }

    @Override
    public boolean[][] possibleMoves() {
        boolean[][] matriz = new boolean[getBoard().getRows()][getBoard().getColumns()];

        markStepMoves(matriz, -1, -1); // nw
        markStepMoves(matriz, -1, 0); // above
        markStepMoves(matriz, -1, 1); // ne
        markStepMoves(matriz, 0, -1); // left
        markStepMoves(matriz, 0, 1); // right
        markStepMoves(matriz, 1, -1); // sw
        markStepMoves(matriz, 1, 0); // below
        markStepMoves(matriz, 1, 1); // se

        return matriz;
    }
}
