package com.sportradar.domain;

class Game {
    private final String homeTeam;
    private final String awayTeam;
    private final long startedOrder;
    private int homeScore;
    private int awayScore;

    Game(String homeTeam, String awayTeam, int homeScore, int awayScore, long startedOrder) {
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.homeScore = homeScore;
        this.awayScore = awayScore;
        this.startedOrder = startedOrder;
    }

    static Game start(String homeTeam, String awayTeam, long startedOrder) {
        return new Game(homeTeam, awayTeam, 0, 0, startedOrder);
    }

    void updateScore(int homeScore, int awayScore) {
        this.homeScore = homeScore;
        this.awayScore = awayScore;
    }

    String getHomeTeam() {
        return homeTeam;
    }

    String getAwayTeam() {
        return awayTeam;
    }

    int getHomeScore() {
        return homeScore;
    }

    int getAwayScore() {
        return awayScore;
    }

    long getStartedOrder() {
        return startedOrder;
    }
}
