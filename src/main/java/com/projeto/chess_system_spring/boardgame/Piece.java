package com.projeto.chess_system_spring.boardgame;

public abstract class Piece {

    protected Position position;

    private Board board;

    public Piece() {
    }

    public Piece(Board board) {
        this.board = board;
    }

    public Board getBoard() {
        return board;
    }

    public abstract boolean[][] possibleMoves();

    public boolean possibleMove(Position position) {
        return possibleMoves()[position.getRow()][position.getColumn()];
    }

    public boolean isThereAnyPossibleMove() {
        boolean[][] matriz = possibleMoves();
        for (int linha = 0; linha < matriz.length; linha++) {
            for (int coluna = 0; coluna < matriz.length; coluna++) {
                if (matriz[linha][coluna]) {
                    return true;
                }
            }
        }
        return false;
    }

}
