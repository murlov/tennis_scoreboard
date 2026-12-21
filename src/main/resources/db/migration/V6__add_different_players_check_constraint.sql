ALTER TABLE matches
ADD CONSTRAINT check_different_players
CHECK (first_player_id <> second_player_id);