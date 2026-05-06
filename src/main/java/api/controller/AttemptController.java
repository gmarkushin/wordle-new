package api.controller;

import api.converter.ConverterGameRequestDto;
import api.dto.CreateAttemptDto;
import api.dto.GameResponseDTO;
import domain.model.game.Game;
import domain.service.ServiceAttempt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/game/attempt")
public class AttemptController {

    ServiceAttempt serviceAttempt;

    @Autowired
    public AttemptController(ServiceAttempt serviceAttempt){
        this.serviceAttempt = serviceAttempt;
    }


    @PostMapping
    public GameResponseDTO makeAttempt(@RequestBody CreateAttemptDto createAttemptDto){
        Game updatedGame = serviceAttempt.processAttempt(createAttemptDto.getGameid(), createAttemptDto.getWord());
        return ConverterGameRequestDto.convertGameToResponseRequestDto(updatedGame);
    }

}
