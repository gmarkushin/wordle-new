package domain.service;

import domain.exceptions.GameListEmpty;
import domain.model.game.Game;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import domain.exceptions.GameNotFoundException;

@Component
public class ServiceGame {

    private GameRepository gameRepository;
    private WordRepository wordRepository;

    @Autowired
    public ServiceGame(GameRepository gameRepository, WordRepository wordRepository){
        this.gameRepository = gameRepository;
        this.wordRepository = wordRepository;
    }

    @Value("${count.maxattempt}")
    private int maxattempts;

    public String getHiddenWord() {
        return wordRepository.getRandomWord();
    }

    public Game createGame(){
        Game game = new Game(getHiddenWord(), maxattempts);
        saveGame(game);
        return game;
    }

    public boolean isTrueWord(String hiddenWord, String extAtt) {
        return hiddenWord.equals(extAtt);
    }

    public void saveGame(Game game) {
        if (game != null) {
            gameRepository.saveGame(game);
        }
    }

    public Game getLastGame(){
        return gameRepository.getLastGame();
    }

    public Game getGameUUID(UUID uuid){
        Optional<Game> gameOptional = Optional.ofNullable(gameRepository.findByUuid(uuid));
        if (gameOptional.isEmpty()) {
            try {
                throw new GameNotFoundException(uuid);
            } catch (GameNotFoundException e) {
                throw new RuntimeException(e);
            }
        }
        return gameOptional.get();
    }

    public List<Game> getAllGames() {
        if (gameRepository.gamelist().isEmpty()){
            try {
                throw new GameListEmpty();
            } catch (GameListEmpty e) {
                throw new RuntimeException(e);
            }
        }
        return gameRepository.gamelist();
    }

}