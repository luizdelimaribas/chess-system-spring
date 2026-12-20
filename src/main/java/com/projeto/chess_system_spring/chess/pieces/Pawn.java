package com.projeto.chess_system_spring.chess.pieces;

import com.projeto.chess_system_spring.boardgame.Board;
import com.projeto.chess_system_spring.boardgame.Position;
import com.projeto.chess_system_spring.chess.ChessPiece;
import com.projeto.chess_system_spring.chess.enums.Color;

public class Pawn extends ChessPiece {

    public Pawn(Board board, Color color) {
        super(board, color);
    }

    @Override
    public boolean[][] possibleMoves() {
        boolean[][] matriz = new boolean[getBoard().getRows()][getBoard().getColumns()];

        int dir = (getColor() == Color.WHITE) ? -1 : 1;
        Position front1 = new Position(position.getRow() + dir, position.getColumn());

        if (isEmpty(front1)) {
            matriz[front1.getRow()][front1.getColumn()] = true;

            Position front2 = new Position(position.getRow() + (2 * dir), position.getColumn());
            if (getMoveCount() == 0 && isEmpty(front2)) {
                matriz[front2.getRow()][front2.getColumn()] = true;
            }

            CaptureIfOpponent(matriz, position.getRow() + dir, position.getColumn() - 1);
            CaptureIfOpponent(matriz, position.getRow() + dir, position.getColumn() + 1);
        }
        return matriz;
    }

    private boolean isEmpty(Position p) {
        return getBoard().positionExists(p) && !getBoard().thereIsAPiece(p);
    }

    private void CaptureIfOpponent(boolean[][] mat, int row, int col) {
        Position p = new Position(row, col);
        if (getBoard().positionExists(p) && isthereOpponetPiece(p)) {
            mat[p.getRow()][p.getColumn()] = true;
        }
    }

    @Override
    public String toString() {
        return "P";
    }

}
