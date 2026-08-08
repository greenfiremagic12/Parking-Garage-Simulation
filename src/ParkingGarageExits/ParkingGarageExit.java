package ParkingGarageExits;

public class ParkingGarageExit {
	int level;
	Alignment aligned;
	Direction side;
	
	
	public ParkingGarageExit(int level, Alignment aligned, Direction side) {
		this.level = level;
		this.aligned = aligned;
		this.side = side;
	}
	
	public int getLevel() {
		return level;
	}
	
	public Alignment getAlignment() {
		return aligned;
	}
	
	public Direction getDirection() {
		return side;
	}
	
	@Override
	public String toString() {
		return "" + level + " " + aligned + " " + side;
	}
	
}



