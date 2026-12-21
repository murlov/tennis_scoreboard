ALTER TABLE matches
ADD CONSTRAINT check_winner_is_player
CHECK (winner_id IN (first_player_id, second_player_id));