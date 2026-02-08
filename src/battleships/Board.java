package battleships;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Board {
	private Square[][] grid;
	private ArrayList<Ship> ships = new ArrayList<Ship>();
	private int size;

	public Board(int size) {
		grid = new Square[size][size];
		this.size = size;

		// initialize squares
		for (int i = 0; i < size; i++) {
			for (int j = 0; j < size; j++) {
				grid[i][j] = new Square();
			}
		}
	}

	/** Returns true if ship is added, otherwise returns false */
	public boolean addShip(int x, int y, char direction, int length, String shipType) {
		Ship ship = new Ship(length, shipType, ships.size());

		// Check ship can be added
		int tmpX = x;
		int tmpY = y;
		for (int i = 0; i < length; i++) {
			if (! (tmpX < size && tmpX >= 0 && tmpY < size && tmpY >= 0)) { // Check if out of range
				return false;
			}
			if (grid[tmpY][tmpX].isShip()) { // Check if already ship
				return false;
			}
			if (direction == 'N') {
				tmpY--;
			} else if (direction == 'S') {
				tmpY++;
			} else if (direction == 'E') {
				tmpX++;
			} else if (direction == 'W') {
				tmpX--;
			}
		}

		// Add ship
		for (int i = 0; i < length; i++) {
			grid[y][x].setShip(ship);
			if (direction == 'N') {
				y--;
			} else if (direction == 'S') {
				y++;
			} else if (direction == 'E') {
				x++;
			} else if (direction == 'W') {
				x--;
			}
		}
		ships.add(ship);
		return true;
	}

	public void addRandomShip(int length, String shipType) {
		Random r = new Random();
		while (!addShip(r.nextInt(size), r.nextInt(size), (r.nextBoolean()) ? 'S' : 'E', length, shipType));
	}

	public void addRandomShips() {
		addRandomShip(5, "Carrier");
		addRandomShip(4, "Battleship");
		addRandomShip(3, "Cruiser");
		addRandomShip(3, "Submarine");
		addRandomShip(2, "Destroyer");
	}

	public void addCustomShip(Scanner s, int length, String shipType) {
		boolean isAdded = false;

		while (!isAdded) {
			System.out.print("Enter location for " + shipType + " of length " + length + ": ");
			String location = s.nextLine();
			int x = location.charAt(0)-'A';
			int y = Integer.parseInt(location.substring(1))-1;

			System.out.print("Enter direction for this ship: ");
			char direction = s.nextLine().charAt(0);

			isAdded = addShip(x, y, direction, length, shipType);
		}
	}

	public void addCustomShips(Scanner s) {
		printShips();
		addCustomShip(s, 5, "Carrier");
		printShips();
		addCustomShip(s, 4, "Battleship");
		printShips();
		addCustomShip(s, 3, "Cruiser");
		printShips();
		addCustomShip(s, 3, "Submarine");
		printShips();
		addCustomShip(s, 2, "Destroyer");
		printShips();
	}

	public void guess(Move move) {
		grid[move.getY()][move.getX()].guess(move);
	}

	public void printBoard() {
		System.out.print(printBoardToString());
	}
	
	public String printBoardToString() {
		String output = "   ";
		for (int i=0; i < size; i++) {
			output += Character.toString('A' + i) + " ";
		}
		output += "\n";
		for (int y = 0; y < size; y++) {
			output += String.format("%02d ", y+1);
			for (int x = 0; x < size; x++) {
				if (grid[y][x].isGuessed()) {
					if (grid[y][x].isShip()) {
						output += "X ";
					} else {
						output += "O ";
					}
				} else {
					output += "- ";
				}
			}
			output += "\n";
		}
		output += "\n";
		return output;
	}

	public void printShips() {
		System.out.print(printShipsToString());
	}
	
	public String printShipsToString() {
		String output = "   ";
		for (int i=0; i < size; i++) {
			output += Character.toString('A' + i) + " ";
		}
		output += "\n";		
		for (int y = 0; y < size; y++) {
			output += String.format("%02d ", y+1);
			for (int x = 0; x < size; x++) {
				if (grid[y][x].isShip()) {
					if (grid[y][x].isGuessed()) {
						output += "X ";
					} else {
						output += grid[y][x].getShipIndex() + " ";
					}
				} else {
					output += "- ";
				}
			}
			output += "\n";
		}
		output += "\n";
		return output;
	}

	public boolean isShipsRemaining() {
		for (Ship ship : ships) {
			if (ship.isFloating()) {
				return true;
			}
		}
		return false;
	}

}
