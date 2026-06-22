package com.sportradar.application.command;

import static com.sportradar.application.command.CommandValidator.requireValidTeams;

public record FinishGameCommand(
    String homeTeam,
    String awayTeam
) {
    public FinishGameCommand {
        requireValidTeams(homeTeam, awayTeam);
    }
}
