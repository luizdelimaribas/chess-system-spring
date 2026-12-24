package com.projeto.chess_system_spring.chess.pieces;

import com.projeto.chess_system_spring.boardgame.Board;
import com.projeto.chess_system_spring.boardgame.Position;
import com.projeto.chess_system_spring.chess.ChessMatch;
import com.projeto.chess_system_spring.chess.ChessPiece;
import com.projeto.chess_system_spring.chess.enums.Color;

public class Pawn extends ChessPiece {

    private ChessMatch chessMatch;

    public Pawn(Board board, Color color, ChessMatch chessMatch) {
        super(board, color);
        this.chessMatch = chessMatch;
    }

    @Override
    public boolean[][] possibleMoves() {
        boolean[][] matriz = new boolean[getBoard().getRows()][getBoard().getColumns()];

        int dir = (getColor() == Color.WHITE) ? -1 : 1;
        int enPassantRow = (getColor() == Color.WHITE) ? 3 : 4;

        Position front1 = new Position(position.getRow() + dir, position.getColumn());

        if (isEmpty(front1)) {
            matriz[front1.getRow()][front1.getColumn()] = true;

            Position front2 = new Position(position.getRow() + (2 * dir), position.getColumn());
            if (getMoveCount() == 0 && isEmpty(front2)) {
                matriz[front2.getRow()][front2.getColumn()] = true;
            }

        }

        CaptureIfOpponent(matriz, position.getRow() + dir, position.getColumn() - 1);
        CaptureIfOpponent(matriz, position.getRow() + dir, position.getColumn() + 1);

        if (position.getRow() == enPassantRow) {
            markEnPassant(matriz, dir, -1);
            markEnPassant(matriz, dir, 1);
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

    private void markEnPassant(boolean[][] matriz, int dir, int colOffset) {
        Position side = new Position(position.getRow(), position.getColumn() + colOffset);
        if (getBoard().positionExists(side) && isthereOpponetPiece(side) &&
                getBoard().piece(side) == chessMatch.getEnPassantVulnerable()) {
            matriz[side.getRow() + dir][side.getColumn()] = true;
        }
    }

    @Override
    public String toString() {
        return "P";
    }

}
