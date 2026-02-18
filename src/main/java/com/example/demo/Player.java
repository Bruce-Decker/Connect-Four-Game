package com.example.demo;

public enum Player {
    RED(1),
    YELLOW(2);

    public final int v;

    Player(int v) {
        this.v = v;
    }

    public Player other() {
        return this == RED ? YELLOW :RED;
    }
}
