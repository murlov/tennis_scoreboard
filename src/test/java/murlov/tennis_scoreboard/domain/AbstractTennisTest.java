package murlov.tennis_scoreboard.domain;

import murlov.tennis_scoreboard.model.domain.Player;
import murlov.tennis_scoreboard.model.domain.UnfinishedMatch;
import org.junit.jupiter.api.BeforeEach;

public abstract class AbstractTennisTest {

    protected Player vasyaPlayer;
    protected Player kolyaPlayer;
    protected UnfinishedMatch unfinishedMatch;

    @BeforeEach
    protected void setUp() {
        vasyaPlayer = new Player(1, "Vasya");
        kolyaPlayer = new Player(2, "Kolya");
        unfinishedMatch = new UnfinishedMatch(
                vasyaPlayer,
                kolyaPlayer
        );
    }

    protected void addPoints(int vasyaPlayerGamePoints, int kolyaPlayerGamePoints) {
        addPoints(Math.min(vasyaPlayerGamePoints, kolyaPlayerGamePoints));
        if (Math.max(vasyaPlayerGamePoints, kolyaPlayerGamePoints) == vasyaPlayerGamePoints) {
            addPoints(vasyaPlayerGamePoints - kolyaPlayerGamePoints, vasyaPlayer.name());
        } else {
            addPoints(kolyaPlayerGamePoints - vasyaPlayerGamePoints, kolyaPlayer.name());
        }
    }

    protected void addGames(int vasyaPlayerGames, int kolyaPlayerGames) {
        addGames(Math.min(vasyaPlayerGames, kolyaPlayerGames));
        if (Math.max(vasyaPlayerGames, kolyaPlayerGames) == vasyaPlayerGames) {
            addGames(vasyaPlayerGames - kolyaPlayerGames, vasyaPlayer.name());
        } else {
            addGames(kolyaPlayerGames - vasyaPlayerGames, kolyaPlayer.name());
        }
    }

    protected void addSets(int numberOfSets, String playerName) {
        for (int i = 0; i < numberOfSets; i++) {
            addGames(6, playerName);
        }
    }

    private void addPoints(int numberOfPoints, String playerName) {
        for (int i = 0; i < numberOfPoints; i++) {
            unfinishedMatch.addPoint(playerName);
        }
    }

    private void addPoints(int numberOfPoints) {
        for (int i = 0; i < numberOfPoints; i++) {
            unfinishedMatch.addPoint(vasyaPlayer.name());
            unfinishedMatch.addPoint(kolyaPlayer.name());
        }
    }

    private void addGames(int numberOfGames, String playerName) {
        int numberOfPoints = unfinishedMatch.getTennisSet().isTieBreakActive() ? 7 : 4;
        for (int i = 0; i < numberOfGames; i++) {
            addPoints(numberOfPoints, playerName);
        }
    }

    private void addGames(int numberOfGames) {
        int numberOfPoints = unfinishedMatch.getTennisSet().isTieBreakActive() ? 7 : 4;
        for (int i = 0; i < numberOfGames; i++) {
            addPoints(numberOfPoints, vasyaPlayer.name());
            addPoints(numberOfPoints, kolyaPlayer.name());
        }
    }
}
