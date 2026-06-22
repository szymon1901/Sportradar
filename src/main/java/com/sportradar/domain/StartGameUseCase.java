package com.sportradar.domain;

import com.sportradar.application.command.StartGameCommand;
import com.sportradar.common.exception.BusinessValidationException;

import static com.sportradar.common.exception.ErrorMessage.GAME_ALREADY_EXISTS;
import static com.sportradar.common.exception.ErrorMessage.TEAM_ALREADY_PLAYING;
import static com.sportradar.domain.Game.start;

class StartGameUseCase {
    private final GameCommandRepository gameRepository;
    private final ScoreBoardDomainMapper mapper;

    StartGameUseCase(GameCommandRepository gameRepository, ScoreBoardDomainMapper mapper) {
        this.gameRepository = gameRepository;
        this.mapper = mapper;
    }

    void execute(StartGameCommand command) {
        ensureGameDoesNotExist(command);
        ensureTeamsAreAvailable(command);

        Game game = start(command.homeTeam(), command.awayTeam(), gameRepository.nextStartedOrder());

        gameRepository.save(mapper.toEntity(game));
    }

    private void ensureGameDoesNotExist(StartGameCommand command) {
        gameRepository.find(command.homeTeam(), command.awayTeam()).ifPresent(game -> {
            throw new BusinessValidationException(GAME_ALREADY_EXISTS);
        });
    }

    private void ensureTeamsAreAvailable(StartGameCommand command) {
        if (gameRepository.existsByTeam(command.homeTeam()) || gameRepository.existsByTeam(command.awayTeam())) {
            throw new BusinessValidationException(TEAM_ALREADY_PLAYING);
        }
    }
}
