package murlov.tennis_scoreboard.mapper;

import murlov.tennis_scoreboard.dto.PointResponseDto;
import murlov.tennis_scoreboard.model.domain.snapshot.UnfinishedMatchSnapshot;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PointMapper {

    @Mapping(target = "firstPlayerScore", source = "firstPlayerScoreSnapshot")
    @Mapping(target = "secondPlayerScore", source = "secondPlayerScoreSnapshot")
    PointResponseDto toDto(UnfinishedMatchSnapshot unfinishedMatchSnapshot);
}
