package com.sportradar.repository;

import com.sportradar.application.model.GameModel;
import com.sportradar.domain.ScoreBoardQueryRepository;
import java.util.Comparator;
import java.util.List;

import static java.util.Comparator.comparingLong;
import static java.util.Comparator.reverseOrder;

public class InMemoryScoreBoardQueryRepository implements ScoreBoardQueryRepository {
    private final ScoreBoardDataStore dataStore;

    public InMemoryScoreBoardQueryRepository(ScoreBoardDataStore dataStore) {
        this.dataStore = dataStore;
    }

    @Override
    public List<GameModel> getSummary() {
        return dataStore.getGames().values().stream()
            .sorted(summaryComparator())
            .map(this::toModel)
            .toList();
    }

    private Comparator<GameEntity> summaryComparator() {
        return comparingLong(GameEntity::getTotalScore).reversed()
            .thenComparing(
                GameEntity::getStartedOrder,
                reverseOrder()
            );
    }

    private GameModel toModel(GameEntity game) {
        return new GameModel(
            game.getHomeTeam(),
            game.getAwayTeam(),
            game.getHomeScore(),
            game.getAwayScore()
        );
    }
}
