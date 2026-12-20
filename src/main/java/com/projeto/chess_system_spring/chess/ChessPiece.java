package com.projeto.chess_system_spring.chess;

import com.projeto.chess_system_spring.boardgame.Board;
import com.projeto.chess_system_spring.boardgame.Piece;
import com.projeto.chess_system_spring.boardgame.Position;
import com.projeto.chess_system_spring.chess.enums.Color;

public abstract class ChessPiece extends Piece {

    private Color color;
    private int moveCount;

    public ChessPiece(Board board, Color color) {
        super(board);
        this.color = color;
    }

    public Color getColor() {
        return color;
    }

    public int getMoveCount() {
        return moveCount;
    }

    public void increaseMoveCount() {
        moveCount++;
    }

    public void decreaseMoveCount() {
        moveCount--;
    }

    public ChessPosition getChessPosition() {
        return ChessPosition.fromPosition(position);
    }

    protected boolean isthereOpponetPiece(Position position) {
        ChessPiece piece = (ChessPiece) getBoard().piece(position);
        return piece != null && piece.getColor() != color;
    }

    protected void markLineMoves(boolean[][] matriz, int rowStep, int columnStep) {
        Position positionChecked = new Position(position.getRow() + rowStep, position.getColumn() + columnStep);

        while (getBoard().positionExists(positionChecked) && !getBoard().thereIsAPiece(positionChecked)) {
            matriz[positionChecked.getRow()][positionChecked.getColumn()] = true;
            positionChecked.setValues(positionChecked.getRow() + rowStep, positionChecked.getColumn() + columnStep);
        }
        if (getBoard().positionExists(positionChecked) && isthereOpponetPiece(positionChecked)) {
            matriz[positionChecked.getRow()][positionChecked.getColumn()] = true;
        }

    }

    protected void markStepMoves(boolean[][] matriz, int rowOffSet, int coluOffSet) {
        Position posi = new Position(position.getRow() + rowOffSet, position.getColumn() + coluOffSet);
        if (getBoard().positionExists(posi) && (!getBoard().thereIsAPiece(posi) || isthereOpponetPiece(posi))) {
            matriz[posi.getRow()][posi.getColumn()] = true;
        }
    }

}
