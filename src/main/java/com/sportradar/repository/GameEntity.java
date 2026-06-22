package com.sportradar.repository;

public class GameEntity {
    private final String homeTeam;
    private final String awayTeam;
    private final int homeScore;
    private final int awayScore;
    private final long startedOrder;

    public GameEntity(String homeTeam, String awayTeam, int homeScore, int awayScore, long startedOrder) {
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.homeScore = homeScore;
        this.awayScore = awayScore;
        this.startedOrder = startedOrder;
    }

    public String getHomeTeam() {
        return homeTeam;
    }

    public String getAwayTeam() {
        return awayTeam;
    }

    public int getHomeScore() {
        return homeScore;
    }

    public int getAwayScore() {
        return awayScore;
    }

    public long getStartedOrder() {
        return startedOrder;
    }

    long getTotalScore() {
        return (long) homeScore + awayScore;
    }
}
