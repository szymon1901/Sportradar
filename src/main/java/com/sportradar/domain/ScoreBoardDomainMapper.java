package com.sportradar.domain;

import com.sportradar.repository.GameEntity;

public class ScoreBoardDomainMapper {
    Game toDomain(GameEntity entity) {
        return new Game(
            entity.getHomeTeam(),
            entity.getAwayTeam(),
            entity.getHomeScore(),
            entity.getAwayScore(),
            entity.getStartedOrder()
        );
    }

    GameEntity toEntity(Game game) {
        return new GameEntity(
            game.getHomeTeam(),
            game.getAwayTeam(),
            game.getHomeScore(),
            game.getAwayScore(),
            game.getStartedOrder()
        );
    }
}
