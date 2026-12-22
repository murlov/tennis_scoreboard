package murlov.tennis_scoreboard.mapper;

import murlov.tennis_scoreboard.dto.FinishedMatchResponseDto;
import murlov.tennis_scoreboard.dto.UnfinishedMatchResponseDto;
import murlov.tennis_scoreboard.model.domain.FinishedMatch;
import murlov.tennis_scoreboard.model.domain.GamePoints;
import murlov.tennis_scoreboard.model.domain.TennisSet;
import murlov.tennis_scoreboard.model.domain.UnfinishedMatch;
import murlov.tennis_scoreboard.model.domain.snapshot.PlayerScoreSnapshot;
import murlov.tennis_scoreboard.model.domain.snapshot.UnfinishedMatchSnapshot;
import murlov.tennis_scoreboard.model.entity.MatchEntity;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MatchMapper {

    @Mapping(target = "firstPlayerScore", source = "firstPlayerScoreSnapshot")
    @Mapping(target = "secondPlayerScore", source = "secondPlayerScoreSnapshot")
    UnfinishedMatchResponseDto toDto(UnfinishedMatchSnapshot unfinishedMatchSnapshot);

    @Mapping(target = "firstPlayerScoreSnapshot", expression = "java(toFirstPlayerScoreSnapshot(unfinishedMatch))")
    @Mapping(target = "secondPlayerScoreSnapshot", expression = "java(toSecondPlayerScoreSnapshot(unfinishedMatch))")
    @Mapping(target = "winnerName", expression = "java(toWinnerName(unfinishedMatch))")
    UnfinishedMatchSnapshot toSnapshot(UnfinishedMatch unfinishedMatch);

    default PlayerScoreSnapshot toFirstPlayerScoreSnapshot(UnfinishedMatch unfinishedMatch) {
        TennisSet tennisSet = unfinishedMatch.getTennisSet();

        return new PlayerScoreSnapshot(
                unfinishedMatch.getFirstPlayer().name(),
                mapGamePoints(tennisSet.getGame().getFirstPlayerGamePoints(), tennisSet.isTieBreakActive()),
                tennisSet.getFirstPlayerGames(),
                unfinishedMatch.getFirstPlayerSets(),
                mapTieBreakPoints(tennisSet.getTieBreak().getFirstPlayerTieBreakPoints(), tennisSet.isTieBreakActive())
        );
    }

    default PlayerScoreSnapshot toSecondPlayerScoreSnapshot(UnfinishedMatch unfinishedMatch) {
        TennisSet tennisSet = unfinishedMatch.getTennisSet();

        return new PlayerScoreSnapshot(
                unfinishedMatch.getSecondPlayer().name(),
                mapGamePoints(tennisSet.getGame().getSecondPlayerGamePoints(), tennisSet.isTieBreakActive()),
                tennisSet.getSecondPlayerGames(),
                unfinishedMatch.getSecondPlayerSets(),
                mapTieBreakPoints(tennisSet.getTieBreak().getSecondPlayerTieBreakPoints(), tennisSet.isTieBreakActive())
        );
    }

    default GamePoints mapGamePoints(GamePoints gamePoints, boolean isTieBreakActive) {
        return isTieBreakActive ? null : gamePoints;
    }

    default Integer mapTieBreakPoints(Integer tieBreakPoints, boolean isTieBreakActive) {
        return isTieBreakActive ? tieBreakPoints : null;
    }

    default String toWinnerName(UnfinishedMatch unfinishedMatch) {
        return unfinishedMatch.getWinnerName().orElse(null);
    }

    @Mapping(target = "firstPlayerName", source = "firstPlayerEntity.name")
    @Mapping(target = "secondPlayerName", source = "secondPlayerEntity.name")
    @Mapping(target = "winnerName", source = "winnerEntity.name")
    FinishedMatch toDomain(MatchEntity matchEntity);

    List<FinishedMatch> toDomain(List<MatchEntity> matchEntity);

    FinishedMatchResponseDto toDto(FinishedMatch finishedMatch);

    List<FinishedMatchResponseDto> toDto(List<FinishedMatch> finishedMatches);
}
