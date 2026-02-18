package com.example.demo;
import java.util.*;

public class GameState {

    public final UUID id;
    public final int rows;
    public final int cols;
    public final int connect;

    public final int [][] board;

    public Player currentPlayer;
    public GameStatus status;
    public Player winner;

    public GameState(UUID id, int rows, int cols, int connect) {
        this.id = id;
        this.rows = rows;
        this.cols = cols;
        this.connect = connect;
        this.board = new int [rows][cols];
        this.currentPlayer = Player.RED;
        this.status = GameStatus.IN_PROGRESS;
        this.winner = null;
    }
}
