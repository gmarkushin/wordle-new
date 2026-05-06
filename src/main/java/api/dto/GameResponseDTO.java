package api.dto;

import domain.model.attempt.AttemptResoult;


import java.util.List;
import java.util.UUID;


public class GameResponseDTO {
    private UUID id;
    private int currentAttempt;
    private int maxAttempts;
    private List<AttemptResoult> attempts; //нельзя модельку
    private boolean gameActive;
    private String message;
    private String hiddenWord;

            public UUID getId() { return id; }
            public void setId(UUID id) { this.id = id; }

            public int getCurrentAttempt() { return currentAttempt; }
            public void setCurrentAttempt(int currentAttempt) { this.currentAttempt = currentAttempt; }

            public int getMaxAttempts() { return maxAttempts; }
            public void setMaxAttempts(int maxAttempts) { this.maxAttempts = maxAttempts; }

            public List<AttemptResoult> getAttempts() { return attempts; }
            public void setAttempts(List<AttemptResoult> attempts) { this.attempts = attempts; }

            public boolean isGameActive() { return gameActive; }
            public void setGameActive(boolean gameActive) { this.gameActive = gameActive; }

            public String getMessage() { return message; }
            public void setMessage(String message) { this.message = message; }

            public String getHiddenWord() { return hiddenWord; }
            public void setHiddenWord(String hiddenWord) { this.hiddenWord = hiddenWord;
        }
        }