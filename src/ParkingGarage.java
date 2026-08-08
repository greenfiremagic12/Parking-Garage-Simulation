import java.util.Arrays;
import java.util.Comparator;

import ParkingGarageExits.*;

public class ParkingGarage extends Main {
	int levels;
	int rows;
	int columns;
	int spaces;
	Car[][][] cars;
	
	ParkingGarageExit[] exits;
	int numOfExits;
	int[][] exitSpots;

	public ParkingGarage(int levels, int rows, int columns, int exits) {
		this.levels = levels;
		this.rows = rows;
		this.columns = columns;
		this.spaces = levels * rows * columns;
		
		this.numOfExits = exits;
		this.exits = new ParkingGarageExit[numOfExits];
		this.exitSpots = new int[numOfExits][3];

		cars = new Car[levels][rows][columns];
		makeAllNone();
	}
 // //
	// DATA MANIPULATION//
	// //

	void makeAllNone() {
		for (int i = 0; i < cars.length; i++) {
			for (int j = 0; j < cars[i].length; j++) {
				for (int k = 0; k < cars[i][j].length; k++) {
					cars[i][j][k] = new Car(false, i, j, k);
				}
			}
		}
	}

	public void initDist() {
		for (Car[][] bigArray : garage.cars) {
			for (Car[] smallArray : bigArray) {
				for (Car car : smallArray) {
					car.calcNearCars();
					car.distance = car.getDistanceFromExit();
					car.calcFavor();
				}
			}
		}
	}
	
	void importExit(ParkingGarageExit newExit) {
		if (exits[0] == null) {
			exits[0] = newExit;
		} else {
			ParkingGarageExit temp = exits[1];
			int i = 1;
			while (temp != null) {
				i++;
				temp = exits[i];
			}
			exits[i] = newExit;
		}
		
		// Stack overflow helped on this line https://www.geeksforgeeks.org/arrays-sort-in-java-with-examples/
		Arrays.sort(exits, Comparator.nullsLast(
			Comparator.comparingInt((ParkingGarageExit t) -> t.getLevel())
			.thenComparing(ParkingGarageExit::getDirection)
			.thenComparing(ParkingGarageExit::getAlignment)));
		
		int count = exits.length;
		for (int i = 0; i < exits.length; i++) {
			if (exits[i] != null) {
				count--;
			}
			if (count == 0) {
				for (int j = 0; j < exits.length; j++) {
					importExitSpot(j);
				}
			}
		}
	}
	
	void importExitSpot(int i) {
		exitSpots[i][0] = exits[i].getLevel();
		
		switch (exits[i].getDirection()) {
			case NORTH:
				exitSpots[i][1] = 1;
				exitSpots[i][2] = importAlignment(exits[i].getAlignment(), exits[i].getDirection());
				break;
			case EAST:
				exitSpots[i][2] = garage.cars[0][0].length;
				exitSpots[i][2] = importAlignment(exits[i].getAlignment(), exits[i].getDirection());
				break;
			case SOUTH:
				exitSpots[i][1] = garage.cars[0].length ;
				exitSpots[i][2] = importAlignment(exits[i].getAlignment(), exits[i].getDirection());
				break;
			case WEST:
				exitSpots[i][2] = 1;
				exitSpots[i][2] = importAlignment(exits[i].getAlignment(), exits[i].getDirection());
				break;
			default:
				pw.println("Something broke");
		}
	}
	int importAlignment(Alignment alignment, Direction xOrY) {
		switch (xOrY) {
		case EAST:
			switch (alignment) {
			case CENTER:
				return (int) (garage.cars[0][0].length / 2);
			case LEFT:
				return (int) (garage.cars[0][0].length);
			case RIGHT:
				return 1;
			default:
				pw.println("Something broke");
				return 0;
			}
		case WEST:
			switch (alignment) {
			case CENTER:
				return (int) (garage.cars[0][0].length / 2);
			case LEFT:
				return 1;
			case RIGHT:
				return (int) (garage.cars[0][0].length);
			default:
				pw.println("Something broke");
				return 0;
			}
		default:
			switch (alignment) {
			case CENTER:
				return (int) (garage.cars[0].length / 2);
			case LEFT:
				return 1;
			case RIGHT:
				return (int) (garage.cars[0].length);
			default:
				pw.println("Something broke");
				return 0;
			}
		}
	}
	
	Car getCarAtSpot(int... spot) { 
		Car car = cars[spot[0]][spot[1]][spot[2]];
		if (car != null)
			return cars[spot[0]][spot[1]][spot[2]];
		return null;
	}

	void changeLevels(int newLevels) {
		levels = newLevels;
		cars = new Car[levels][rows][columns];
//		makeAllNone();
		pw.println("Renovated Levels: " + newLevels);
	}

	void changeRows(int newRows) {
		rows = newRows;
		cars = new Car[levels][rows][columns];
//		makeAllNone();
		pw.println("Renovated Rows: " + newRows);
	}

	void changeColumns(int newColumns) {
		columns = newColumns;
		cars = new Car[levels][rows][columns];
//		makeAllNone();
		pw.println("Renovated Columns: " + newColumns);
	}

	void changeSpaces(int newSpaces) {
		spaces = newSpaces;
		pw.println("Renovated Spaces: " + newSpaces);
	}

	void moveCar(Car car, int... dest) {
		cars[dest[0]][dest[1]][dest[2]] = car;
		cars[car.spotLevel][car.spotRow][car.spotColumn] = new Car(false, car.spotLevel, car.spotRow, car.spotColumn);

		for (int i = 0; i < 3; i++) {
			car.changeValue(i, String.valueOf(dest[i]));
		}
	}

	void removeCar(int... spot){
		cars[spot[0]][spot[1]][spot[2]] = new Car(false, spot[0], spot[1], spot[2]);
		try {
			for (int row = spot[1] - 1; row < spot[1] + 2; row++) {
				for (int column = spot[2] - 1; column < spot[2] + 2; column++) {
					garage.cars[spot[0]][row][column].calcNearCars();
				}
			}
		} catch (Exception e) {}	}

	String getInfo() {
		return "Levels: " + levels + ", Rows: " + rows + ", Columns: " + columns + ", Spaces: " + spaces + ", Exits:" + numOfExits;
	}
}
