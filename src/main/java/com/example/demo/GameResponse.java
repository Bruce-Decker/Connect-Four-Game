package com.example.demo;

import java.util.UUID;

public class GameResponse {
    public UUID id;
    public int rows;
    public int cols;
    public int connect;
    public int [][] board;
    public String currentPlayer;
    public String status;
    public String winner;
}
