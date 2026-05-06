package domain.service;

import domain.model.game.Game;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.UUID;
import domain.exceptions.GameNotFoundException;


@Component
public class ServiceGame {

    private GameRepository gameRepository;
    private WordRepository wordRepository;
    private MessageSource messageSource;

    @Autowired
    public ServiceGame(GameRepository gameRepository, WordRepository wordRepository, MessageSource messageSource){
        this.gameRepository = gameRepository;
        this.wordRepository = wordRepository;
        this.messageSource = messageSource;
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
            Locale locale = LocaleContextHolder.getLocale();
            throw new GameNotFoundException(messageSource.getMessage("game.notfound", null, locale));
        }
        return gameOptional.get();
    }

    public List<Game> getAllGames() {
        return gameRepository.gamelist();
    }

}