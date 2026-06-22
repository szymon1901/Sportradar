package com.sportradar.application.model;

public record GameModel(
    String homeTeam,
    String awayTeam,
    int homeScore,
    int awayScore
) {
    public long totalScore() {
        return (long) homeScore + awayScore;
    }
}
