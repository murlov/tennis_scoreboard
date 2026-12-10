package murlov.tennis_scoreboard.model;

import murlov.tennis_scoreboard.model.domain.GamePoints;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class GameTest extends AbstractTennisTest{

    @BeforeEach
    void setUpGame() {
        setUp();
    }

    @Test
    void addingPointAtFortyFortyShouldGiveAdvantage() {
        addPoints(3, 3);

        unfinishedMatch.addPoint("Kolya");

        assertAll(
                () -> assertEquals(GamePoints.FORTY, unfinishedMatch.getTennisSet().getGame().getFirstPlayerGamePoints(), "Vasya must have forty points"),
                () -> assertEquals(GamePoints.ADVANTAGE, unfinishedMatch.getTennisSet().getGame().getSecondPlayerGamePoints(), "Kolya must have advantage"),
                () -> assertEquals(0, unfinishedMatch.getTennisSet().getFirstPlayerGames(), "Vasya must have zero games"),
                () -> assertEquals(0, unfinishedMatch.getTennisSet().getSecondPlayerGames(), "Kolya must have zero games")
        );
    }

    @ParameterizedTest
    @ValueSource(ints = {0,1,2})
    void addingPointAtFortyAgainstLowerScoreShouldWinGame(int points) {
        addPoints(3, points);

        unfinishedMatch.addPoint("Vasya");

        assertAll(
                () -> assertEquals(GamePoints.ZERO, unfinishedMatch.getTennisSet().getGame().getFirstPlayerGamePoints(), "Vasya's points must reset to zero after winning the game"),
                () -> assertEquals(GamePoints.ZERO, unfinishedMatch.getTennisSet().getGame().getSecondPlayerGamePoints(), "Kolya's points must reset to zero after Vasya wins the game"),
                () -> assertEquals(1, unfinishedMatch.getTennisSet().getFirstPlayerGames(), "Vasya must have one game"),
                () -> assertEquals(0, unfinishedMatch.getTennisSet().getSecondPlayerGames(), "Kolya must have zero games")
        );
    }


    @Test
    void addingPointAtAdvantageAgainstFortyShouldWinGame() {
        addPoints(5,4);

        unfinishedMatch.addPoint("Vasya");

        assertAll(
                () -> assertEquals(GamePoints.ZERO, unfinishedMatch.getTennisSet().getGame().getFirstPlayerGamePoints(), "Vasya's points must reset to zero after winning the game"),
                () -> assertEquals(GamePoints.ZERO, unfinishedMatch.getTennisSet().getGame().getSecondPlayerGamePoints(), "Kolya's points must reset to zero after Vasya wins the game"),
                () -> assertEquals(1, unfinishedMatch.getTennisSet().getFirstPlayerGames(), "Vasya must have one game"),
                () -> assertEquals(0, unfinishedMatch.getTennisSet().getSecondPlayerGames(), "Kolya must have zero games")
        );
    }

    @Test
    void addingPointAtAdvantageAgainstFortyShouldGiveFortyForty() {
        addPoints(5,4);

        unfinishedMatch.addPoint("Kolya");

        assertAll(
                () -> assertEquals(GamePoints.FORTY, unfinishedMatch.getTennisSet().getGame().getFirstPlayerGamePoints(), "Vasya must have forty points"),
                () -> assertEquals(GamePoints.FORTY, unfinishedMatch.getTennisSet().getGame().getSecondPlayerGamePoints(), "Kolya must have forty points"),
                () -> assertEquals(0, unfinishedMatch.getTennisSet().getFirstPlayerGames(), "Vasya must have zero games"),
                () -> assertEquals(0, unfinishedMatch.getTennisSet().getSecondPlayerGames(), "Kolya must have zero games")
        );
    }
}