package api;

import api.dto.ErrorResponse;
import domain.exceptions.GameNotActiveException;
import domain.exceptions.GameNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ControllerAdvice {
    @ExceptionHandler(GameNotFoundException.class)
    @ResponseStatus // Возворащать статус
    public static ErrorResponse ErrGameNF(GameNotFoundException err){
        return new ErrorResponse(HttpStatus.NOT_FOUND.value(), err.getMessage());
    }

    @ExceptionHandler(GameNotActiveException.class)
    public static ErrorResponse ErrGameNoActive(GameNotActiveException err){
      return new ErrorResponse(HttpStatus.I_AM_A_TEAPOT.value(), err.getMessage());
    }

}
