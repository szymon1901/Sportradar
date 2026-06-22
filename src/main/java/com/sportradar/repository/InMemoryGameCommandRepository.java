package com.sportradar.repository;

import com.sportradar.domain.GameCommandRepository;
import com.sportradar.repository.ScoreBoardDataStore.GameKey;
import java.util.Optional;

import static java.util.Optional.ofNullable;

public class InMemoryGameCommandRepository implements GameCommandRepository {
    private final ScoreBoardDataStore dataStore;

    public InMemoryGameCommandRepository(ScoreBoardDataStore dataStore) {
        this.dataStore = dataStore;
    }

    @Override
    public void save(GameEntity game) {
        dataStore.getGames().put(toKey(game.getHomeTeam(), game.getAwayTeam()), game);
    }

    @Override
    public Optional<GameEntity> find(String homeTeam, String awayTeam) {
        return ofNullable(dataStore.getGames().get(toKey(homeTeam, awayTeam)));
    }

    @Override
    public boolean existsByTeam(String teamName) {
        return dataStore.getGames().values().stream()
            .anyMatch(game -> game.getHomeTeam().equals(teamName)
                || game.getAwayTeam().equals(teamName));
    }

    @Override
    public long nextStartedOrder() {
        return dataStore.nextStartedOrder();
    }

    @Override
    public void delete(String homeTeam, String awayTeam) {
        dataStore.getGames().remove(toKey(homeTeam, awayTeam));
    }

    private GameKey toKey(String homeTeam, String awayTeam) {
        return new GameKey(homeTeam, awayTeam);
    }
}
