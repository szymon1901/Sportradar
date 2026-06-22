package com.sportradar.domain;

import com.sportradar.application.model.GameModel;
import com.sportradar.application.query.ScoreBoardQueryUseCase;
import java.util.List;

public class ScoreBoardQueryService implements ScoreBoardQueryUseCase {
    private final ScoreBoardQueryRepository queryRepository;

    public ScoreBoardQueryService(ScoreBoardQueryRepository queryRepository) {
        this.queryRepository = queryRepository;
    }

    @Override
    public List<GameModel> getSummary() {
        return queryRepository.getSummary();
    }
}
