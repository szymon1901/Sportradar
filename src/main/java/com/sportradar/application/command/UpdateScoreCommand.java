package com.sportradar.application.command;

import com.sportradar.common.exception.CommandValidationException;

import static com.sportradar.application.command.CommandValidator.requireValidTeams;

public record UpdateScoreCommand(
    String homeTeam,
    String awayTeam,
    int homeScore,
    int awayScore
) {
    public UpdateScoreCommand {
        requireValidTeams(homeTeam, awayTeam);

        if (homeScore < 0 || awayScore < 0) {
            throw new CommandValidationException("Scores cannot be negative");
        }
    }
}
