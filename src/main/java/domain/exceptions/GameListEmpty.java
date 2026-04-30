package domain.exceptions;

public class GameListEmpty extends Exception{

    public GameListEmpty(String message){
        super(message);
    }

    public GameListEmpty(){
        super("Список игр пуст.");
    }


}
