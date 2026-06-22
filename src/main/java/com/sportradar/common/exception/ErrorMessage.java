package com.sportradar.common.exception;

public enum ErrorMessage {
    GAME_ALREADY_EXISTS("This game is already in progress."),
    GAME_NOT_FOUND("The requested game is not in progress."),
    TEAM_ALREADY_PLAYING("One of the teams is already playing another game.");

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
