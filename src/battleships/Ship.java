package battleships;

public class Ship {
	private int length;
	private String shipType;
	private int floatingSections;
	private int shipIndex;
	
	public Ship(int length, String shipType, int shipIndex) {
		this.length = length;
		this.floatingSections = length;
		this.shipType = shipType;
		this.shipIndex = shipIndex;
	}
	
	public void hit(Move move) {
		floatingSections--;
		move.setHit();
		if (!isFloating()) {
			move.setShipSunk();
			move.setShipLength(length);
			move.setShipType(shipType);
		}
	}
	
	public boolean isFloating() {
		return floatingSections > 0;
	}
	
	public int getShipIndex() {
		return shipIndex;
	}
}
