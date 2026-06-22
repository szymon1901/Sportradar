package com.sportradar.domain;

import com.sportradar.repository.GameEntity;
import java.util.Optional;

public interface GameCommandRepository {
    void save(GameEntity game);

    Optional<GameEntity> find(String homeTeam, String awayTeam);

    boolean existsByTeam(String teamName);

    long nextStartedOrder();

    void delete(String homeTeam, String awayTeam);
}
