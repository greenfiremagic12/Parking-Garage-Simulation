public class Car extends Main{
	int spotLevel;
	int spotRow;
	int spotColumn;
	
	double favorability = 0;
	double distance;
	int time;
	int nearCars;
	int socialability;

	String name;

	public Car(int spotLevel, int spotRow, int spotColumn, String name) {
		this.spotLevel = spotLevel;
		this.spotRow = spotRow;
		this.spotColumn = spotColumn;
		this.name = name;
		
		this.distance = getDistanceFromExit();
		this.favorability = 100000000;
	
	}

	public Car(boolean real, int spotLevel, int spotRow, int spotColumn) {
		if (real == false) {
			this.name = "No Car";

			this.spotLevel = spotLevel;
			this.spotRow = spotRow;
			this.spotColumn = spotColumn;
			
			this.nearCars = 0;
			this.distance = 0d;
			this.favorability = 0;
		}
	}

	void changeValue(int value, String toUse) {
		switch (value) {
		case 0:
			spotLevel = Integer.parseInt(toUse);
			break;
		case 1:
			spotRow = Integer.parseInt(toUse);
			break;
		case 2:
			spotColumn = Integer.parseInt(toUse);
			break;
		case 3:
			name = toUse;
			break;
		default:
			// code block
		}
	}
	
	public double getDistanceFromExit() {
		int count = garage.exits.length;
		for (int i = 0; i < garage.exits.length; i++) {
			if (garage.exits[i] != null) {
				count--;
			}
			
			double closest = Double.MAX_VALUE;
			if (count == 0) {
				for (int j = 0; j < garage.exits.length; j++) {
					if (closest > getDistance(garage.exitSpots[j])) {
//						pw.println(String.valueOf(getDistance(garage.exitSpots[j])));
						closest = getDistance(garage.exitSpots[j]);
					}
				}
				return closest;
			}
		}
		return 0;
	}
	
	public double getDistance(int[] spot) {
//		int garageLevelSize = (int) Math.sqrt(Math.pow((double)garage.levels / 2, 2) + Math.pow((double)garage.rows / 2, 2));
		return (Math.sqrt(
				Math.pow((spot[0] - (spotLevel + 1)) * 15, 2) + 
				Math.pow((spot[2] - (spotRow + 1)), 2) + 
				Math.pow((spot[1] - (spotColumn + 1)), 2)));
	}
	
	public void calcFavor() {
		calcNearCars();
		favorability = ((distance * (Math.random() * 10) - (nearCars * 2) + socialability)) * (0.8 + Math.random()/2.5);
	}
	
	public void calcNearCars() {
		int numCars = 0;
		int level = spotLevel;
		for (int row = spotRow - 1; row < spotRow + 2; row++) {
			for (int column = spotColumn - 1; column < spotColumn + 2; column++) {
				try {
					if (!((row == spotRow) && (column == spotColumn))) {
						if (!(garage.cars[level][row][column].name.toLowerCase().equals("no car"))) {
//							pw.println(garage.cars[level][row][column].name + "" );
							numCars++;
						}
					}
				} catch (Exception e) {}
				}
			}
		nearCars = numCars;
		}
	
	
	public void increaseNumCar() {
		nearCars++;
	}
	
	public void increaseTime() {
		time += (int)(Math.random()*6);
	}
	
	public double getInfoDistance() {
		return distance;
	}
	
	public double getFavorability() {
		return favorability;
	}

	public int getNearCars() {
		return nearCars;
	}
	
	public String toString() {
		return name + ": Level: " + (int)(spotLevel + 1) + ", Row: " + (int)(spotRow + 1) + ", Column: " + (int)(spotColumn + 1);
	}
}

