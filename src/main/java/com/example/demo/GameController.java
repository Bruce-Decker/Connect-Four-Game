package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.util.*;


@RestController
@RequestMapping("/api/games")
public class GameController {
    private final GameService service;

    public GameController(GameService service) {
        this.service = service;
    }

    @PostMapping
    public GameResponse create(@RequestBody(required = false) CreateGameRequest request) throws Exception {
        return toResponse(service.create(request));
    }

    @GetMapping("/{id}")
    public GameResponse get(@PathVariable UUID id) throws Exception {
        return toResponse(service.get(id));
    }

    @PostMapping("/{id}/moves")
    public GameResponse move(@PathVariable UUID id, @RequestBody MoveRequest req) throws Exception {
        return toResponse(service.move(id, req.column));

    }

    @PostMapping("/{id}/restart")
    public GameResponse restart(@PathVariable UUID id) throws Exception {
        return toResponse((service.restart(id)));
    }


    private GameResponse toResponse(GameState gameState) {
           GameResponse r = new GameResponse();
           r.id = gameState.id;
           r.rows = gameState.rows;
           r.cols = gameState.cols;
           r.connect = gameState.connect;
           r.board = gameState.board;
           r.currentPlayer = gameState.currentPlayer.name();
           r.status = gameState.status.name();
           r.winner = (gameState.winner == null) ? null : gameState.winner.name();
           return r;
    }
}
