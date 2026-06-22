package com.sportradar.repository;

import java.util.LinkedHashMap;
import java.util.Map;

public class ScoreBoardDataStore {
    private final Map<GameKey, GameEntity> games = new LinkedHashMap<>();
    private long startedOrderSequence;

    Map<GameKey, GameEntity> getGames() {
        return games;
    }

    long nextStartedOrder() {
        return ++startedOrderSequence;
    }

    record GameKey(String homeTeam, String awayTeam) {
    }
}
