package com.sportradar.domain;

import com.sportradar.application.command.FinishGameCommand;
import com.sportradar.common.exception.BusinessValidationException;

import static com.sportradar.common.exception.ErrorMessage.GAME_NOT_FOUND;

class FinishGameUseCase {
    private final GameCommandRepository gameRepository;

    FinishGameUseCase(GameCommandRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    void execute(FinishGameCommand command) {
        ensureGameExists(command);
        gameRepository.delete(command.homeTeam(), command.awayTeam());
    }

    private void ensureGameExists(FinishGameCommand command) {
        gameRepository.find(command.homeTeam(), command.awayTeam())
            .orElseThrow(() -> new BusinessValidationException(GAME_NOT_FOUND));
    }
}
