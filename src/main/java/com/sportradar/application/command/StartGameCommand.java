package com.sportradar.application.command;

import static com.sportradar.application.command.CommandValidator.requireValidTeams;

public record StartGameCommand(
    String homeTeam,
    String awayTeam
) {
    public StartGameCommand {
        requireValidTeams(homeTeam, awayTeam);
    }
}
