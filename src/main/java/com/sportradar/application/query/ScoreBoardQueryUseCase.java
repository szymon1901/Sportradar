package com.sportradar.application.query;

import com.sportradar.application.model.GameModel;
import java.util.List;

public interface ScoreBoardQueryUseCase {
    List<GameModel> getSummary();
}
