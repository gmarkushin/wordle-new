package api.controller;

import api.converter.ConverterGameRequestDto;
import api.dto.GameResponseDTO;
import domain.model.game.Game;
import domain.service.ServiceAttempt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/game/attempt")
public class AttemptController {

    ServiceAttempt serviceAttempt;

    @Autowired
    public AttemptController(ServiceAttempt serviceAttempt){
        this.serviceAttempt = serviceAttempt;
    }


    @PostMapping("/")
    public GameResponseDTO makeAttempt(@RequestParam("word") String word, @RequestParam("gameid") UUID gameid){

        Game updatedGame = serviceAttempt.processAttempt(gameid, word);
        return ConverterGameRequestDto.convertGameToResponseRequestDto(updatedGame);

    }

}
