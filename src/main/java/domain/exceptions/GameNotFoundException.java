package domain.exceptions;

import java.util.UUID;

public class GameNotFoundException extends Exception{
    public GameNotFoundException(UUID GameId){
        super("\u041D\u0435 \u043D\u0430\u0439\u0434\u0435\u043D\u0430 \u0438\u0433\u0440\u0430 \u0441 ID: " + String.valueOf(GameId)); //идея сама так делает. Можно заменить на Game with ID + "" + "not found"
    }
}
