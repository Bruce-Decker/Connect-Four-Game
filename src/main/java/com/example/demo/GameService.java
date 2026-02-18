package com.example.demo;

import org.springframework.stereotype.Service;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;


@Service
public class GameService {
    private final ConcurrentHashMap<UUID, GameState> store = new ConcurrentHashMap<>();

    public GameState create(CreateGameRequest request) throws Exception {
        int rows = (request != null && request.rows != null ) ? request.rows : 6;
        int cols = (request != null && request.cols != null ) ? request.cols : 7;
        int connect = (request != null && request.connect != null) ? request.connect : 4;

        if (rows < 4 || cols < 4 || connect < 3) {
            throw new Exception("Invalid dimensions or connect length");
        }
        UUID uuid = UUID.randomUUID();
        GameState gameState = new GameState(uuid, rows, cols, connect);
        store.put(uuid, gameState);
        return gameState;
    }

    public GameState get(UUID id) throws Exception {
        GameState gameState = store.get(id);
        if (gameState == null) {
            throw new Exception("Game not found");
        }
        return gameState;

    }


    public GameState move(UUID id, int col) throws Exception {
        GameState gameState = get(id);
        synchronized (gameState) {
            GameEngine.applyMoveAndUpdate(gameState, col);
            return gameState;
        }
    }

    public GameState restart(UUID id) throws Exception {
        GameState old= get(id);
        GameState fresh = new GameState(id, old.rows, old.cols, old.connect);
        store.put(id, fresh);
        return fresh;
    }
}
