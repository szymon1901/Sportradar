package com.sportradar.common.exception;

public abstract class ScoreBoardException extends RuntimeException {
    private final ErrorMessage errorMessage;

    ScoreBoardException(ErrorMessage errorMessage) {
        super(errorMessage.getMessage());
        this.errorMessage = errorMessage;
    }

    ScoreBoardException(String message) {
        super(message);
        this.errorMessage = null;
    }

    public ErrorMessage getErrorMessage() {
        return errorMessage;
    }
}
