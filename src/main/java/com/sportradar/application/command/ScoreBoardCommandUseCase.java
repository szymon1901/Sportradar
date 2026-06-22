package com.sportradar.application.command;

public interface ScoreBoardCommandUseCase {
    void handle(StartGameCommand command);

    void handle(FinishGameCommand command);

    void handle(UpdateScoreCommand command);
}
