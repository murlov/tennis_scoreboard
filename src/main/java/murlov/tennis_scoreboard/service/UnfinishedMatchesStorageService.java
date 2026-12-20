package murlov.tennis_scoreboard.service;

import murlov.tennis_scoreboard.model.domain.UnfinishedMatch;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class UnfinishedMatchesStorageService {

    private final Map<UUID, UnfinishedMatch> matches;

    public UnfinishedMatchesStorageService() {
        matches = new ConcurrentHashMap<>();
    }

    public void save(UnfinishedMatch match) {
        matches.put(match.getUuid(), match);
    }

    public Optional<UnfinishedMatch> get(UUID uuid) {
        return Optional.ofNullable(matches.get(uuid));
    }

    public boolean isExists(UUID matchUuid) {
        return matches.containsKey(matchUuid);
    }

    public void remove(UUID uuid) {
        matches.remove(uuid);
    }
}
