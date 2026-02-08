package battleships;

import java.util.Scanner;

public class Game {

	public static void singleGame() {
		Scanner s = new Scanner(System.in);

		Board board = new Board(10);
		//board.addRandomShips();
		board.addCustomShips(s);

		while (board.isShipsRemaining()) {
			board.printBoard();

			System.out.print("Enter your guess: ");
			String guess = s.nextLine();
			Move move = new Move(guess);
			board.guess(move);
			if (move.isHit()) {
				System.out.println("HIT");
			}
			if (move.isShipSunk()) {
				System.out.println(move.getShipType() + " of length " + move.getShipLength() + " sunk");
			}
		}
		System.out.println("All ships sunk");
		board.printBoard();

		s.close();
	}

	public static void twoPlayerGame() {
		Scanner s = new Scanner(System.in);

		Board[] boards = {new Board(10), new Board(10)};

		// add ships
		for (int i=0; i<2; i++) {
			System.out.println("Player " + (i+1));
			//boards[i].addRandomShips();
			boards[i].addCustomShips(s);
		}


		while (boards[0].isShipsRemaining() && boards[1].isShipsRemaining()) {
			for (int i=0; i<2; i++) {
				System.out.println("Player " + (i+1));

				boards[i].printBoard();

				System.out.print("Enter your guess: ");
				String guess = s.nextLine();
				Move move = new Move(guess);
				boards[i].guess(move);
				if (move.isHit()) {
					System.out.println("HIT");
				}
				if (move.isShipSunk()) {
					System.out.println(move.getShipType() + " of length " + move.getShipLength() + " sunk");
				}

				boards[i].printBoard();

				if (!boards[i].isShipsRemaining()) {
					System.out.println("All ships sunk");
					System.out.println("Player " + (i+1) + " wins!");
					break;
				}
				System.out.println("----------------------");
			}
		}
		s.close();
	}


	public static void main(String[] args) {
		singleGame();
		//twoPlayerGame();
	}

}
