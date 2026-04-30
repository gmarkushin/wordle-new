package api.converter;
import api.dto.AttemptResultDTO;
import domain.model.attempt.AttemptResoult;

public class ConverterAttemptResoultResponseDto {

       public static AttemptResultDTO converterAttemotResoultToAttemptResoultResponseDto(AttemptResoult attemptResoult){
           AttemptResultDTO attemptResultDTO = new AttemptResultDTO();
           attemptResultDTO.setAttempt(attemptResoult.getAttemptResoult());
           attemptResultDTO.setResult(attemptResoult.getAttemptResoult());
           attemptResultDTO.setStatus(attemptResoult.getStatusCode());
           attemptResultDTO.setAttemptNumber(attemptResoult.getCnt());
           return attemptResultDTO;
       }

       //конвертер для списка тут

}
