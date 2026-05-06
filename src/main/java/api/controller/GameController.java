package api.controller;


import api.converter.ConverterGameRequestDto;
import api.dto.GameResponseDTO;
import domain.model.game.Game;
import domain.service.ServiceAttempt;
import domain.service.ServiceGame;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/game")
public class GameController {

    private ServiceGame serviceGame;

    @Autowired
    public GameController(ServiceGame serviceGame, ServiceAttempt serviceAttempt){
        this.serviceGame = serviceGame;
    }

    @PostMapping
    public GameResponseDTO createGameResponseDTO() {
        Game game = serviceGame.createGame();
        return ConverterGameRequestDto.convertGameToResponseRequestDto(game);
    }

    @GetMapping
    public List<GameResponseDTO> getAllGames() {
        List<Game> games = serviceGame.getAllGames();
        List<GameResponseDTO> listGamesDTO = ConverterGameRequestDto.convertGameListToResponseListDto(games);
        return listGamesDTO;
    }

    @GetMapping("/{id}")
    public GameResponseDTO getGameid(@PathVariable UUID id) {
        Game foundedGame = serviceGame.getGameUUID(id);
        return ConverterGameRequestDto.convertGameToResponseRequestDto(foundedGame);
    }

}