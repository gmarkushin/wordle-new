package api.converter;

import api.dto.GameResponseDTO;
import domain.model.game.Game;

import java.util.List;
import java.util.stream.Collectors;

public class ConverterGameRequestDto {
    public static GameResponseDTO convertGameToResponseRequestDto(Game game){
        GameResponseDTO gameResponseDTO = new GameResponseDTO();
        gameResponseDTO.setId(game.getUid());
        gameResponseDTO.setCurrentAttempt(game.getCnt());
        gameResponseDTO.setMaxAttempts(game.getMaxAttempts());
        gameResponseDTO.setAttempts(game.getResList());
        gameResponseDTO.setGameActive(game.isGameActive());
        gameResponseDTO.setHiddenWord(game.getHiddenWord());
        return gameResponseDTO;
    }

    public static List<GameResponseDTO> convertGameListToResponseListDto(List<Game> games){
        return games.stream()
                .map(ConverterGameRequestDto::convertGameToResponseRequestDto)
                .collect(Collectors.toList());
    }
}
