package com.sportradar;

import com.sportradar.application.command.FinishGameCommand;
import com.sportradar.application.command.ScoreBoardCommandUseCase;
import com.sportradar.application.command.StartGameCommand;
import com.sportradar.application.command.UpdateScoreCommand;
import com.sportradar.application.model.GameModel;
import com.sportradar.application.query.ScoreBoardQueryUseCase;
import com.sportradar.domain.GameCommandRepository;
import com.sportradar.domain.ScoreBoardCommandService;
import com.sportradar.domain.ScoreBoardDomainMapper;
import com.sportradar.domain.ScoreBoardQueryRepository;
import com.sportradar.domain.ScoreBoardQueryService;
import com.sportradar.repository.InMemoryGameCommandRepository;
import com.sportradar.repository.InMemoryScoreBoardQueryRepository;
import com.sportradar.repository.ScoreBoardDataStore;
import java.util.List;

public class FootballWorldCupScoreBoard {
    private final ScoreBoardCommandUseCase commandService;
    private final ScoreBoardQueryUseCase queryService;

    public FootballWorldCupScoreBoard() {
        ScoreBoardDataStore dataStore = new ScoreBoardDataStore();
        GameCommandRepository commandRepository = new InMemoryGameCommandRepository(dataStore);
        ScoreBoardQueryRepository queryRepository = new InMemoryScoreBoardQueryRepository(dataStore);
        ScoreBoardDomainMapper mapper = new ScoreBoardDomainMapper();

        this.commandService = new ScoreBoardCommandService(commandRepository, mapper);
        this.queryService = new ScoreBoardQueryService(queryRepository);
    }

    public void startGame(String homeTeam, String awayTeam) {
        commandService.handle(new StartGameCommand(homeTeam, awayTeam));
    }

    public void finishGame(String homeTeam, String awayTeam) {
        commandService.handle(new FinishGameCommand(homeTeam, awayTeam));
    }

    public void updateScore(String homeTeam, String awayTeam, int homeScore, int awayScore) {
        commandService.handle(new UpdateScoreCommand(homeTeam, awayTeam, homeScore, awayScore));
    }

    public List<GameModel> getSummary() {
        return queryService.getSummary();
    }
}
