package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

	/*
			How Connect 4 works
		Setup
		The game is played on a grid.
		Turns
		Players alternate turns, dropping a single disc into one of the open slots at the top of any column.
		Gravity
		Discs fall straight down and occupy the lowest available space within that column.
		Objective
		The primary goal is to create a contiguous line of four of your own discs before your opponent does.
		Blocking
		A key element of strategy is blocking your opponent from achieving their own four-in-a-row.
		Winning/Draw
		The first player to successfully get four in a row wins. If the entire board is filled and neither player has connected four discs, the game ends in a draw.
		No Passing
		Players must make a move on their turn
		Part One
		Display the game of 6x7 board of connect 4 with UI elements (could be div with different colors)
		No need to make it beautiful
		Receive player input
		Part Two
		Check for win (and draw) conditions and display winner
		Thinking through any potential edge cases that we have to design
		Designing for extensibility (e.g., different game board dimensions and / or the ability to play Connect Three, Connect Five, etc.)
		Suggestions/predictions for next best move
	 */

	public static void main(String[] args) {
		// POST /api/games
		// {"row": 1, "cols": 2, "connect": 4}
		// GET /api/games/{id}
		// POST /api/games/{id}/restart
		SpringApplication.run(DemoApplication.class, args);
	}

}
