package battleships;

public class Square {
	private boolean isGuessed;
	private Ship ship;
	
	public boolean isGuessed() {
		return isGuessed;
	}
	
	public boolean isShip() {
		return ship != null;
	}
	
	public int getShipIndex() {
		return ship.getShipIndex();
	}
	
	public void setShip(Ship ship) {
		this.ship = ship;
	}
	
	public void guess(Move move) {
		if (ship != null) {
			if (!isGuessed) {
				ship.hit(move);
			}
		}
		isGuessed = true;

	}
}
