package domain.service;

import domain.exceptions.GameNotActiveException;
import domain.model.attempt.Attempt;
import domain.model.attempt.AttemptResoult;
import domain.model.game.Game;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Component;

import java.util.Locale;
import java.util.UUID;

@Component
public class ServiceAttempt {

    private WordRepository wordRepository;
    private GameRepository gameRepository;
    private MessageSource messageSource;
    @Autowired
    public ServiceAttempt(WordRepository wordRepository, GameRepository gameRepository, MessageSource messageSource){
        this.wordRepository = wordRepository;
        this.gameRepository = gameRepository;
        this.messageSource = messageSource;
    }

    private static final char LET_TRUE = '!';
    private static final char LET_FALSE = 'X';
    private static final String NO_CORR_ATT = "Некорректная попытка";
    private static final String WIN_ATT = "Победа!";
    private static final String NO_EXISTS = "Неизвестное слово";

    @Value("${count.maxletter}")
    private int maxletters;

    public boolean isWinWord(String hiddenWord, String extAtt) {
        return hiddenWord.equals(extAtt);
    }

    public Attempt createAttempt(String word){
        return new Attempt(word, maxletters);
    }

    public char[] checkAttempt(String hiddenWord, Attempt attempt) {
        int len = attempt.getAttempt().length();
        char[] result = new char[len];
        for (int i = 0; i < len; i++) {
            char currentChar = attempt.getAttempt().charAt(i);
            if (currentChar == hiddenWord.charAt(i)) {
                result[i] = currentChar;
            } else if (hiddenWord.contains(String.valueOf(currentChar))) {
                result[i] = LET_TRUE;
            } else {
                result[i] = LET_FALSE;
            }
        }
        return result;
    }

    public Game processAttempt(UUID gameUuid, String word) {
        Attempt attempt = createAttempt(word);
        Game game = gameRepository.findByUuid(gameUuid);

        if (!game.isGameActive()) {
            Locale locale = LocaleContextHolder.getLocale();
            throw new GameNotActiveException(messageSource.getMessage("game.notactive",null, locale));
        }

        AttemptResoult attemptResoult;

        if (!attempt.validAttempt()) {
            attemptResoult = new AttemptResoult(Code.ERR_ATTEMPT, NO_CORR_ATT, game.getCnt(), attempt);
        }
        else if (isWinWord(game.getHiddenWord(), attempt.getAttempt())) {
            attemptResoult = new AttemptResoult(Code.WIN_ATTEMPT, WIN_ATT, game.getCnt(), attempt);
            game.addResList(attemptResoult);
            gameRepository.saveGame(game);
            return game;
        }
        else if (!wordRepository.wordExists(attempt.getAttempt())) {
            attemptResoult = new AttemptResoult(Code.NO_EX_WORD, NO_EXISTS, game.getCnt(), attempt);
        }
        else {
            String resultString = new String(checkAttempt(game.getHiddenWord(), attempt));
            attemptResoult = new AttemptResoult(Code.COR_ATTEMPT, resultString, game.getCnt(), attempt);
            game.cntUp();
        }
        game.addResList(attemptResoult);
        gameRepository.saveGame(game);
        return game;
    }

}