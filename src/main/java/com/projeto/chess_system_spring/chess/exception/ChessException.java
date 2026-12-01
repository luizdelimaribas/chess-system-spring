package com.projeto.chess_system_spring.chess.exception;

import com.projeto.chess_system_spring.boardgame.exception.BoardException;

public class ChessException extends BoardException {

    public ChessException(String message) {
        super(message);
    }
}
