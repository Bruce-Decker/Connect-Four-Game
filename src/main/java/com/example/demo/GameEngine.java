package com.example.demo;

public class GameEngine {

    public static int drop(GameState gameState, int col) throws Exception {
        if (gameState.status != GameStatus.IN_PROGRESS) {
            throw new Exception("Game has ended");
        }

        if (col < 0 || col >= gameState.cols) {
            throw new Exception("Column out of index or range");
        }

        for (int r = gameState.rows - 1; r >= 0; r--) {
            if (gameState.board[r][col] == 0) {
                if (gameState.board[r][col] == 0) {
                    gameState.board[r][col] = gameState.currentPlayer.v;
                    return r;
                }
            }
        }

        throw new Exception("Column is full");
    }

    public static void applyMoveAndUpdate(GameState gameState, int col) throws Exception {
        int row = drop(gameState, col);
        if (isWinner(gameState, row, col, gameState.currentPlayer.v)) {
            gameState.status = GameStatus.WIN;
            gameState.winner = gameState.currentPlayer;
            return;
        }

        if (isDraw(gameState)) {
            gameState.status = GameStatus.DRAW;
            return;
        }
        gameState.currentPlayer = gameState.currentPlayer.other();

    }

    private static boolean isDraw(GameState gameState) {
        for (int c = 0; c < gameState.cols; c++) {
            if (gameState.board[0][c] == 0) {
                return false;
            }
        }
        return true;
    }


    public static boolean isWinner(GameState gameState, int r, int c, int piece) {
        return countLine(gameState, r, c, piece, 0, 1) >= gameState.connect ||
                countLine(gameState, r, c, piece, 1, 0) >= gameState.connect ||
                countLine(gameState, r, c, piece, 1, 1) >= gameState.connect ||
                countLine(gameState, r, c, piece, 1, -1) >= gameState.connect;
    }

    public static int countLine(GameState g, int r, int c, int piece, int dr, int dc) {
        int count = 1;
        count += countDir(g, r, c, piece, dr, dc);
        count += countDir(g, r, c, piece, -dr, -dc);
        return count;
    }

    public static  int countDir(GameState gameState, int r, int c, int piece, int dr, int dc) {
        int cnt = 0;
        int rr = r + dr;
        int cc = c + dc;
        while (rr >= 0 && rr < gameState.rows && cc >= 0 && cc < gameState.cols && gameState.board[rr][cc] == piece) {
            cnt++;
            rr += dr;
            cc += dc;
        }
        return cnt;
    }

}
