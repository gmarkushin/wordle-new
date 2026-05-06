package api.dto;

import java.util.UUID;

public class CreateAttemptDto {
    private String word;
    private UUID gameid;

    public CreateAttemptDto(String word, UUID gameid){
        this.word = word;
        this.gameid = gameid;
    }

    public String getWord() {
        return word;
    }

    public UUID getGameid() {
        return gameid;
    }
}
