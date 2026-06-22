package com.sportradar;

import com.sportradar.application.model.GameModel;
import com.sportradar.common.exception.BusinessValidationException;
import com.sportradar.common.exception.CommandValidationException;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.sportradar.common.exception.ErrorMessage.GAME_ALREADY_EXISTS;
import static com.sportradar.common.exception.ErrorMessage.GAME_NOT_FOUND;
import static com.sportradar.common.exception.ErrorMessage.TEAM_ALREADY_PLAYING;
import static java.util.List.of;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FootballWorldCupScoreBoardTest {
    private FootballWorldCupScoreBoard scoreBoard;

    @BeforeEach
    void setUp() {
        scoreBoard = new FootballWorldCupScoreBoard();
    }

    @Test
    void shouldStartGameWithInitialZeroToZeroScore() {
        scoreBoard.startGame("Mexico", "Canada");

        assertEquals(
            of(new GameModel("Mexico", "Canada", 0, 0)),
            scoreBoard.getSummary()
        );
    }

    @Test
    void shouldFinishGameAndRemoveItFromScoreBoard() {
        scoreBoard.startGame("Mexico", "Canada");

        scoreBoard.finishGame("Mexico", "Canada");

        assertTrue(scoreBoard.getSummary().isEmpty());
    }

    @Test
    void shouldUpdateScoreOfAnActiveGame() {
        scoreBoard.startGame("Mexico", "Canada");

        scoreBoard.updateScore("Mexico", "Canada", 0, 5);

        assertEquals(
            of(new GameModel("Mexico", "Canada", 0, 5)),
            scoreBoard.getSummary()
        );
    }

    @Test
    void shouldReturnSummaryOrderedByTotalScoreAndThenMostRecentlyStarted() {
        startAndUpdate("Mexico", "Canada", 0, 5);
        startAndUpdate("Spain", "Brazil", 10, 2);
        startAndUpdate("Germany", "France", 2, 2);
        startAndUpdate("Uruguay", "Italy", 6, 6);
        startAndUpdate("Argentina", "Australia", 3, 1);

        assertEquals(
            of(
                new GameModel("Uruguay", "Italy", 6, 6),
                new GameModel("Spain", "Brazil", 10, 2),
                new GameModel("Mexico", "Canada", 0, 5),
                new GameModel("Argentina", "Australia", 3, 1),
                new GameModel("Germany", "France", 2, 2)
            ),
            scoreBoard.getSummary()
        );
    }

    @Test
    void shouldRejectStartingTheSameActiveGameTwice() {
        scoreBoard.startGame("Mexico", "Canada");

        BusinessValidationException exception = assertThrows(
            BusinessValidationException.class,
            () -> scoreBoard.startGame("Mexico", "Canada")
        );

        assertEquals(GAME_ALREADY_EXISTS, exception.getErrorMessage());
    }

    @Test
    void shouldRejectTeamAlreadyPlayingAnotherGame() {
        scoreBoard.startGame("Mexico", "Canada");

        BusinessValidationException exception = assertThrows(
            BusinessValidationException.class,
            () -> scoreBoard.startGame("Mexico", "Brazil")
        );

        assertEquals(TEAM_ALREADY_PLAYING, exception.getErrorMessage());
    }

    @Test
    void shouldRejectAwayTeamAlreadyPlayingAnotherGame() {
        scoreBoard.startGame("Mexico", "Canada");

        BusinessValidationException exception = assertThrows(
            BusinessValidationException.class,
            () -> scoreBoard.startGame("Brazil", "Canada")
        );

        assertEquals(TEAM_ALREADY_PLAYING, exception.getErrorMessage());
    }

    @Test
    void shouldRejectUpdatingGameThatIsNotActive() {
        BusinessValidationException exception = assertThrows(
            BusinessValidationException.class,
            () -> scoreBoard.updateScore("Mexico", "Canada", 1, 0)
        );

        assertEquals(GAME_NOT_FOUND, exception.getErrorMessage());
    }

    @Test
    void shouldRejectFinishingGameThatIsNotActive() {
        BusinessValidationException exception = assertThrows(
            BusinessValidationException.class,
            () -> scoreBoard.finishGame("Mexico", "Canada")
        );

        assertEquals(GAME_NOT_FOUND, exception.getErrorMessage());
    }

    @Test
    void shouldAllowTeamsToStartAnotherGameAfterPreviousGameHasFinished() {
        scoreBoard.startGame("Mexico", "Canada");
        scoreBoard.finishGame("Mexico", "Canada");

        scoreBoard.startGame("Mexico", "Brazil");

        assertEquals(
            of(new GameModel("Mexico", "Brazil", 0, 0)),
            scoreBoard.getSummary()
        );
    }

    @Test
    void shouldRejectNegativeScore() {
        scoreBoard.startGame("Mexico", "Canada");

        assertThrows(
            CommandValidationException.class,
            () -> scoreBoard.updateScore("Mexico", "Canada", -1, 0)
        );
    }

    @Test
    void shouldRejectMissingTeamName() {
        assertThrows(
            CommandValidationException.class,
            () -> scoreBoard.startGame(" ", "Canada")
        );
    }

    @Test
    void shouldRejectGameBetweenTheSameTeam() {
        assertThrows(
            CommandValidationException.class,
            () -> scoreBoard.startGame("Mexico", "Mexico")
        );
    }

    @Test
    void shouldReturnAnUnmodifiableSummary() {
        scoreBoard.startGame("Mexico", "Canada");
        List<GameModel> summary = scoreBoard.getSummary();

        assertEquals(0L, summary.getFirst().totalScore());
        assertThrows(
            UnsupportedOperationException.class,
            () -> summary.add(new GameModel("Spain", "Brazil", 0, 0))
        );
    }

    @Test
    void shouldOrderGamesCorrectlyWhenCombinedScoreExceedsIntegerRange() {
        startAndUpdate("Mexico", "Canada", Integer.MAX_VALUE, Integer.MAX_VALUE);
        startAndUpdate("Spain", "Brazil", 10, 2);

        assertEquals("Mexico", scoreBoard.getSummary().getFirst().homeTeam());
    }

    private void startAndUpdate(String homeTeam, String awayTeam, int homeScore, int awayScore) {
        scoreBoard.startGame(homeTeam, awayTeam);
        scoreBoard.updateScore(homeTeam, awayTeam, homeScore, awayScore);
    }
}
