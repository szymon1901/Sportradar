package com.sportradar.application.command;

import com.sportradar.common.exception.CommandValidationException;

class CommandValidator {
    private CommandValidator() {}

    static void requireValidTeams(String homeTeam, String awayTeam) {
        requireTeamName(homeTeam, "Home team");
        requireTeamName(awayTeam, "Away team");

        if (homeTeam.equals(awayTeam)) {
            throw new CommandValidationException("Home team and away team must be different");
        }
    }

    private static void requireTeamName(String teamName, String fieldName) {
        if (teamName == null || teamName.isBlank()) {
            throw new CommandValidationException(fieldName + " cannot be null or blank");
        }
    }
}
