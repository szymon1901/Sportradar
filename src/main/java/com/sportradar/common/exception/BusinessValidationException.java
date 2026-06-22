package com.sportradar.common.exception;

public class BusinessValidationException extends ScoreBoardException {
    public BusinessValidationException(ErrorMessage errorMessage) {
        super(errorMessage);
    }
}
