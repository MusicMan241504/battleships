package battleships;

public class Move {
	private int x;
	private int y;
	private boolean isHit = false;
	private boolean isShipSunk = false;
	private String shipType;
	private int shipLength;
	
	public boolean isHit() {
		return isHit;
	}

	public void setHit() {
		this.isHit = true;
	}

	public boolean isShipSunk() {
		return isShipSunk;
	}

	public void setShipSunk() {
		this.isShipSunk = true;
	}

	public String getShipType() {
		return shipType;
	}

	public void setShipType(String shipType) {
		this.shipType = shipType;
	}

	public int getShipLength() {
		return shipLength;
	}

	public void setShipLength(int shipLength) {
		this.shipLength = shipLength;
	}
	
	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}

	public Move(int x, int y) {
		this.x = x;
		this.y = y;
	}
	
	public Move(String input) {
		this.x = input.charAt(0)-'A';
		this.y = Integer.parseInt(input.substring(1))-1;
	}
}
