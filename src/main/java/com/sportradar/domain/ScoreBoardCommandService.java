package com.sportradar.domain;

import com.sportradar.application.command.FinishGameCommand;
import com.sportradar.application.command.ScoreBoardCommandUseCase;
import com.sportradar.application.command.StartGameCommand;
import com.sportradar.application.command.UpdateScoreCommand;

public class ScoreBoardCommandService implements ScoreBoardCommandUseCase {
    private final StartGameUseCase startGameUseCase;
    private final FinishGameUseCase finishGameUseCase;
    private final UpdateScoreUseCase updateScoreUseCase;

    public ScoreBoardCommandService(GameCommandRepository gameRepository, ScoreBoardDomainMapper mapper) {
        this.startGameUseCase = new StartGameUseCase(gameRepository, mapper);
        this.finishGameUseCase = new FinishGameUseCase(gameRepository);
        this.updateScoreUseCase = new UpdateScoreUseCase(gameRepository, mapper);
    }

    @Override
    public void handle(StartGameCommand command) {
        startGameUseCase.execute(command);
    }

    @Override
    public void handle(FinishGameCommand command) {
        finishGameUseCase.execute(command);
    }

    @Override
    public void handle(UpdateScoreCommand command) {
        updateScoreUseCase.execute(command);
    }
}
