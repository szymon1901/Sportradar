package com.sportradar.domain;

import com.sportradar.application.command.UpdateScoreCommand;
import com.sportradar.common.exception.BusinessValidationException;

import static com.sportradar.common.exception.ErrorMessage.GAME_NOT_FOUND;

class UpdateScoreUseCase {
    private final GameCommandRepository gameRepository;
    private final ScoreBoardDomainMapper mapper;

    UpdateScoreUseCase(GameCommandRepository gameRepository, ScoreBoardDomainMapper mapper) {
        this.gameRepository = gameRepository;
        this.mapper = mapper;
    }

    void execute(UpdateScoreCommand command) {
        Game game = loadGame(command);
        game.updateScore(command.homeScore(), command.awayScore());
        gameRepository.save(mapper.toEntity(game));
    }

    private Game loadGame(UpdateScoreCommand command) {
        return gameRepository.find(command.homeTeam(), command.awayTeam())
            .map(mapper::toDomain)
            .orElseThrow(() -> new BusinessValidationException(GAME_NOT_FOUND));
    }
}
