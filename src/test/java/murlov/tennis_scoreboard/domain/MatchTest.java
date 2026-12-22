package murlov.tennis_scoreboard.domain;

import murlov.tennis_scoreboard.model.domain.GamePoints;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class MatchTest extends AbstractTennisTest{

    @ParameterizedTest
    @ValueSource(
            ints = {0, 1}
    )
    void winMatch(int sets) {
        addSets(1, vasyaPlayer.name());
        addSets(sets, kolyaPlayer.name());

        addGames(6, 0);

        assertAll(
                () -> assertEquals(GamePoints.LOVE, unfinishedMatch.getTennisSet().getGame().getFirstPlayerGamePoints(), "Vasya must not have any points"),
                () -> assertEquals(GamePoints.LOVE, unfinishedMatch.getTennisSet().getGame().getSecondPlayerGamePoints(), "Kolya must not have any points"),
                () -> assertEquals(0, unfinishedMatch.getTennisSet().getFirstPlayerGames(), "Vasya must not have any games"),
                () -> assertEquals(0, unfinishedMatch.getTennisSet().getFirstPlayerGames(), "Kolya must not have any games"),
                () -> assertEquals(2, unfinishedMatch.getFirstPlayerSets(), "Vasya must have 2 sets"),
                () -> assertEquals(sets, unfinishedMatch.getSecondPlayerSets(), "Kolya must have" + sets + " sets"),
                () -> assertEquals("Vasya", unfinishedMatch.getWinnerName().orElseThrow(), "Vasya must be winner")
        );
    }
}
