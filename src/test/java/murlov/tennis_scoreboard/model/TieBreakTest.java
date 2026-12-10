package murlov.tennis_scoreboard.model;

import murlov.tennis_scoreboard.model.domain.GamePoints;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TieBreakTest extends AbstractTennisTest{

    @BeforeEach
    void setUpTieBreak() {
        setUp();
    }

    @Test
    void tieBreakAtSevenSixMustContinue() {
        addGames(6, 6);

        addPoints(7, 6);

        assertAll(
                () -> assertEquals(7, unfinishedMatch.getTennisSet().getTieBreak().getFirstPlayerTieBreakPoints(), "Vasya must have 7 tie-break points"),
                () -> assertEquals(6, unfinishedMatch.getTennisSet().getTieBreak().getSecondPlayerTieBreakPoints(), "Kolya must have 6 tie-break points"),
                () -> assertEquals(6, unfinishedMatch.getTennisSet().getFirstPlayerGames(), "Vasya's games score must not change"),
                () -> assertEquals(6, unfinishedMatch.getTennisSet().getSecondPlayerGames(), "Kolya's games score must not change"),
                () -> assertTrue(unfinishedMatch.getTennisSet().isTieBreakActive(), "Tie-break must continue")
        );
    }

    @Test
    void winTieBreakAtSevenFive() {
        addGames(6, 6);

        addPoints(7, 5);

        assertAll(
                () -> assertEquals(0, unfinishedMatch.getTennisSet().getTieBreak().getFirstPlayerTieBreakPoints(), "Vasya's tie-break points must be zero"),
                () -> assertEquals(0, unfinishedMatch.getTennisSet().getTieBreak().getSecondPlayerTieBreakPoints(), "Kolya's tie-break points must be zero"),
                () -> assertEquals(GamePoints.ZERO, unfinishedMatch.getTennisSet().getGame().getFirstPlayerGamePoints(), "Vasya must have 0 points"),
                () -> assertEquals(GamePoints.ZERO, unfinishedMatch.getTennisSet().getGame().getSecondPlayerGamePoints(), "Kolya must have 0 points"),
                () -> assertEquals(0, unfinishedMatch.getTennisSet().getFirstPlayerGames(), "Vasya must have 0 games"),
                () -> assertEquals(0, unfinishedMatch.getTennisSet().getSecondPlayerGames(), "Kolya must have 0 games"),
                () -> assertEquals(1, unfinishedMatch.getFirstPlayerSets(), "Vasya must have 1 set"),
                () -> assertEquals(0, unfinishedMatch.getSecondPlayerSets(), "Kolya must not have any set"),
                () -> assertFalse(unfinishedMatch.getTennisSet().isTieBreakActive(), "Tie-break must finish")
        );
    }
}
