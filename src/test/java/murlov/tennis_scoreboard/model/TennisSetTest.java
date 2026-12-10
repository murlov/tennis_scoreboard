package murlov.tennis_scoreboard.model;

import murlov.tennis_scoreboard.model.domain.GamePoints;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class TennisSetTest extends AbstractTennisTest{

    @BeforeEach
    void setUpSet() {
        setUp();
    }

    @Test
    void shouldStartTieBreakWhenGameScoreIsSixAll() {
        addGames(6,6);

        assertTrue(unfinishedMatch.getTennisSet().isTieBreakActive(), "Tie-break flag must be true when tie-break starts");
    }

    @ParameterizedTest
    @ValueSource(ints = {0,1,2,3,4})
    void addingGameAtSixAgainstLowerScoreShouldWinSet(int kolyaGames) {
        addGames(6, kolyaGames);

        assertAll(
                () -> assertEquals(GamePoints.ZERO, unfinishedMatch.getTennisSet().getGame().getFirstPlayerGamePoints(), "Game points must be zero"),
                () -> assertEquals(GamePoints.ZERO, unfinishedMatch.getTennisSet().getGame().getSecondPlayerGamePoints(), "Game points must be zero"),
                () -> assertEquals(0, unfinishedMatch.getTennisSet().getFirstPlayerGames(), "Games must be zero"),
                () -> assertEquals(0, unfinishedMatch.getTennisSet().getSecondPlayerGames(), "Games must be zero"),
                () -> assertEquals(1, unfinishedMatch.getFirstPlayerSets(), "Vasya must have 1 set"),
                () -> assertEquals(0, unfinishedMatch.getSecondPlayerSets(), "Kolya must not have any set")
        );
    }

    @Test
    void setMustBeWonAtSevenFiveWhenScoreIsFiveAll() {
        addGames(6, 5);

        assertAll(
                () -> assertEquals(GamePoints.ZERO, unfinishedMatch.getTennisSet().getGame().getFirstPlayerGamePoints(), "Game points must be zero"),
                () -> assertEquals(GamePoints.ZERO, unfinishedMatch.getTennisSet().getGame().getSecondPlayerGamePoints(), "Game points must be zero"),
                () -> assertEquals(6, unfinishedMatch.getTennisSet().getFirstPlayerGames(), "Vasya must have 6 games"),
                () -> assertEquals(5, unfinishedMatch.getTennisSet().getSecondPlayerGames(), "Kolya must have 5 games"),
                () -> assertEquals(0, unfinishedMatch.getFirstPlayerSets(), "Vasya must not have any set"),
                () -> assertEquals(0, unfinishedMatch.getSecondPlayerSets(), "Kolya must not have any set")
        );

        addGames(1, 0);

        assertAll(
                () -> assertEquals(GamePoints.ZERO, unfinishedMatch.getTennisSet().getGame().getFirstPlayerGamePoints(), "Game points must be zero"),
                () -> assertEquals(GamePoints.ZERO, unfinishedMatch.getTennisSet().getGame().getSecondPlayerGamePoints(), "Game points must be zero"),
                () -> assertEquals(0, unfinishedMatch.getTennisSet().getFirstPlayerGames(), "Vasya must have 0 games"),
                () -> assertEquals(0, unfinishedMatch.getTennisSet().getSecondPlayerGames(), "Kolya must have 0 games"),
                () -> assertEquals(1, unfinishedMatch.getFirstPlayerSets(), "Vasya must have 1 set"),
                () -> assertEquals(0, unfinishedMatch.getSecondPlayerSets(), "Kolya must not have any set")
        );
    }

    @Test
    void winSetByWinningTieBreak() {
        addGames(6, 7);

        assertAll(
                () -> assertEquals(GamePoints.ZERO, unfinishedMatch.getTennisSet().getGame().getFirstPlayerGamePoints(), "Game points must be zero"),
                () -> assertEquals(GamePoints.ZERO, unfinishedMatch.getTennisSet().getGame().getSecondPlayerGamePoints(), "Game points must be zero"),
                () -> assertEquals(0, unfinishedMatch.getTennisSet().getTieBreak().getFirstPlayerTieBreakPoints(), "Tie-break points must be zero"),
                () -> assertEquals(0, unfinishedMatch.getTennisSet().getTieBreak().getSecondPlayerTieBreakPoints(), "Tie-break points must be zero"),
                () -> assertFalse(unfinishedMatch.getTennisSet().isTieBreakActive(), "Tie-break flag must be false when tie-break end"),
                () -> assertEquals(0, unfinishedMatch.getTennisSet().getFirstPlayerGames(), "Vasya must have 0 games"),
                () -> assertEquals(0, unfinishedMatch.getTennisSet().getSecondPlayerGames(), "Kolya must have 0 games"),
                () -> assertEquals(0, unfinishedMatch.getFirstPlayerSets(), "Vasya must not have any set"),
                () -> assertEquals(1, unfinishedMatch.getSecondPlayerSets(), "Kolya must have 1 set")
        );
    }
}
