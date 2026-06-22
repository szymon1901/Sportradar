package com.sportradar.application.command;

import com.sportradar.common.exception.CommandValidationException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CommandValidationTest {

    @Test
    void shouldAcceptValidCommands() {
        assertDoesNotThrow(() -> new StartGameCommand("Mexico", "Canada"));
        assertDoesNotThrow(() -> new FinishGameCommand("Mexico", "Canada"));
        assertDoesNotThrow(() -> new UpdateScoreCommand("Mexico", "Canada", 0, 0));
    }

    @Test
    void shouldRejectNullOrBlankHomeTeamInEveryCommand() {
        assertThrows(CommandValidationException.class, () -> new StartGameCommand(null, "Canada"));
        assertThrows(CommandValidationException.class, () -> new FinishGameCommand("", "Canada"));
        assertThrows(CommandValidationException.class, () -> new UpdateScoreCommand(" ", "Canada", 0, 0));
    }

    @Test
    void shouldRejectNullOrBlankAwayTeamInEveryCommand() {
        assertThrows(CommandValidationException.class, () -> new StartGameCommand("Mexico", null));
        assertThrows(CommandValidationException.class, () -> new FinishGameCommand("Mexico", ""));
        assertThrows(CommandValidationException.class, () -> new UpdateScoreCommand("Mexico", " ", 0, 0));
    }

    @Test
    void shouldRejectSameHomeAndAwayTeamInEveryCommand() {
        assertThrows(CommandValidationException.class, () -> new StartGameCommand("Mexico", "Mexico"));
        assertThrows(CommandValidationException.class, () -> new FinishGameCommand("Mexico", "Mexico"));
        assertThrows(CommandValidationException.class, () -> new UpdateScoreCommand("Mexico", "Mexico", 0, 0));
    }

    @Test
    void shouldRejectNegativeHomeOrAwayScore() {
        assertThrows(CommandValidationException.class, () -> new UpdateScoreCommand("Mexico", "Canada", -1, 0));
        assertThrows(CommandValidationException.class, () -> new UpdateScoreCommand("Mexico", "Canada", 0, -1));
    }
}
