package com.sportradar.domain;

import com.sportradar.application.model.GameModel;
import java.util.List;

public interface ScoreBoardQueryRepository {
    List<GameModel> getSummary();
}
