package com.projeto.chess_system_spring.chess.pieces;

import com.projeto.chess_system_spring.boardgame.Board;
import com.projeto.chess_system_spring.boardgame.Position;
import com.projeto.chess_system_spring.chess.ChessMatch;
import com.projeto.chess_system_spring.chess.ChessPiece;
import com.projeto.chess_system_spring.chess.enums.Color;

public class King extends ChessPiece {

    private ChessMatch chessMatch;

    public King(Board board, Color color, ChessMatch chessMatch) {
        super(board, color);
        this.chessMatch = chessMatch;
    }

    @Override
    public String toString() {
        return "K";
    }

    private boolean testRookCastling(Position Position) {
        if (!getBoard().positionExists(Position)) {
            return false;
        }
        ChessPiece p = (ChessPiece) getBoard().piece(Position);
        return p != null && p instanceof Rook && p.getColor() == getColor() && p.getMoveCount() == 0;
    }

    private void checkCastling(boolean[][] matriz, int rookColOffset) {
        Position rookPosition = new Position(position.getRow(), position.getColumn() + rookColOffset);
        if (!testRookCastling(rookPosition)) {
            return;
        }

        int step = (rookColOffset > 0) ? 1 : -1;
        int distance = Math.abs(rookColOffset);

        for (int x = 1; x < distance; x++) {
            Position between = new Position(position.getRow(), position.getColumn() + (x * step));
            if (getBoard().piece(between) != null) {
                return;
            }
        }
        matriz[position.getRow()][position.getColumn() + (2 * step)] = true;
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

        if (getMoveCount() == 0 && !chessMatch.getCheck()) {
            checkCastling(matriz, 3);
            checkCastling(matriz, -4);
        }

        return matriz;
    }
}
