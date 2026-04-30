package domain.exceptions;

public class GameNotActiveException extends Exception{
    public GameNotActiveException(String message){
        super(message);
    }

    public GameNotActiveException(){
        super("Игра завершена");
    }
}
