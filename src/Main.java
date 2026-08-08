import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

import ParkingGarageExits.Alignment;
import ParkingGarageExits.Direction;
import ParkingGarageExits.ParkingGarageExit;

public class Main {
	
	public static final String ANSI_RESET = "\u001B[0m";
	public static final String ANSI_BLACK = "\u001B[30m";
	public static final String ANSI_RED = "\u001B[31m";
	public static final String ANSI_GREEN = "\u001B[32m";
	public static final String ANSI_YELLOW = "\u001B[33m";
	public static final String ANSI_BLUE = "\u001B[34m";
	public static final String ANSI_PURPLE = "\u001B[35m";
	public static final String ANSI_CYAN = "\u001B[36m";
	public static final String ANSI_WHITE = "\u001B[37m";
	
	public static final String ANSI_BLACK_BACKGROUND = "\u001B[40m";
	public static final String ANSI_RED_BACKGROUND = "\u001B[41m";
	public static final String ANSI_GREEN_BACKGROUND = "\u001B[42m";
	public static final String ANSI_YELLOW_BACKGROUND = "\u001B[43m";
	public static final String ANSI_BLUE_BACKGROUND = "\u001B[44m";
	public static final String ANSI_PURPLE_BACKGROUND = "\u001B[45m";
	public static final String ANSI_CYAN_BACKGROUND = "\u001B[46m";
	public static final String ANSI_WHITE_BACKGROUND = "\u001B[47m";
	
	static PrintWriter pw1 = new PrintWriter(System.out, true);
	static PrintWriter pw2 = new PrintWriter(System.out, true);
	static MultiPrintWriter pw = new MultiPrintWriter(pw1, pw2);
	static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

	static ParkingGarage garage = new ParkingGarage(1, 1, 1, 1);
	static File file = new File("Data/Data.data");
	
	static Object object = new Object();
	public static Thread myThread;
	
	static boolean randomQ = false;
	static boolean simStart = false;
	static double busyness = 100;
	static String[] randomName = {"John","Johnathan","Johnny","Joe","Joenathan","Jo","Jack","Jill","Jeff","Julian","Juliard","Juan","Juan Carlos","Jesus","Jerald","Jerry","Jeremy","Juan Carlos III","Jartholemew"};
	static int level = 0;
	
	public static void main(String[] args){
		pw.println(ANSI_RESET + ANSI_YELLOW + "Welcome! To start, type " + ANSI_CYAN + "'initialize'" + ANSI_YELLOW + " to build your garage!");
		pw.println("Afterwards, type " + ANSI_CYAN + "'help'" + ANSI_YELLOW + " to bring up a list of commands that you can use!" + ANSI_GREEN);
		
		threadMaker();
		
		while (true) {
			inputError();
		}
	}
	
	/*/////////////////////////////////////////////////////////
	 *                                                        /
	 * SIMULATION                                             /
	 *                                                        /
	 */////////////////////////////////////////////////////////
	
	static void levelCheck() throws IOException{
		if(level == 0) {
			pw.println(ANSI_RESET + ANSI_YELLOW + "Which level would you like to start on?");
			pw.println(ANSI_RESET + ANSI_YELLOW + "Say " + ANSI_CYAN + "'change level'" + ANSI_YELLOW + " to change the level at any point in the simulation!" + ANSI_GREEN);
			level = Integer.parseInt(br.readLine());
			simStart = false;
		}
	}
	
	static void simulationManager() {
		simStart = false;
		int[] storedLocation = new int[3];
		double storedFavorability = Double.MAX_VALUE;
		for (Car[][] bigArray : garage.cars) {
			for (Car[] smallArray : bigArray) {
				for (Car car : smallArray) {
					if (!(car.name.toLowerCase().equals("no car"))) {
						
						car.increaseTime();
						
						car.favorability = 1000;
						if(car.time > 10) {
							backgroundManager("remove car", "", new int[] {car.spotLevel + 1, car.spotRow + 1, car.spotColumn + 1}, new int[] {});
						}
					} else {
						car.calcFavor();
						if(car.favorability < storedFavorability) {
							storedLocation[0] = car.spotLevel + 1;
							storedLocation[1] = car.spotRow + 1;
							storedLocation[2] = car.spotColumn + 1;
							storedFavorability = car.favorability;
						}
					}
				}
			}
		}
		if(true) {
			if ((storedLocation[0] != 0) && (Math.random() < busyness)){
				backgroundManager("new car", randomName[(int)(Math.random()*19)], new int[] {storedLocation[0], storedLocation[1], storedLocation[2]}, new int[] {});
			}
		}
	}
	
	
	/*/////////////////////////////////////////////////////////
	 * 														  /
	 * IMPUT AND OUTPUT MANAGER (FORGROUND)                   /
	 *														  /
	 */////////////////////////////////////////////////////////
	static void inputError() {
		try {
			inputManager();
		} catch (Exception e) {
			pw.println(ANSI_RED + "Something went wrong" + ANSI_GREEN);
			inputError();
		}
	}
	
	static boolean started = false;
	static void inputManager() throws IOException {
         
		String line = "";
		line = br.readLine();
		
		if ((line.toLowerCase().equals("help")) && (started != true)) {
			printBlank();
			
			started = true;
			pw.println(ANSI_RESET + ANSI_YELLOW + "This is a virtual garage! In real life, this software would be used to find the most \noptimal spots for new cars, along with managing data. However, this program \nserves as a simluation, instead, due to the lack of a physical garage.");
			pw.println("Type " + ANSI_CYAN + "'help'" + ANSI_YELLOW + " again for a list of commands. Can be typed in any sort of capitalization." + ANSI_GREEN);
		} else if (line.toLowerCase().equals("help")) {
			printBlank();
			
			// AVALIABLE COMMANDS
			pw.println(ANSI_RESET + ANSI_YELLOW + ANSI_CYAN + "\"New Car\""+ ANSI_YELLOW + ": Create a new car at spot X, X, X");
			pw.println(ANSI_CYAN + "\"Get Car\"" + ANSI_YELLOW + ": Reads the data of a car at spot X, X, X");
			pw.println(ANSI_CYAN + "\"Remove Car\"" + ANSI_YELLOW + ": Deletes the data of a car at spot X, X, X");
			pw.println(ANSI_CYAN + "\"Move Car\"" + ANSI_YELLOW + ": Moves the data of a car at spot X, X, X to a different spot X, X, X");
			pw.println(ANSI_CYAN + "\"Start Simulation\"" + ANSI_YELLOW + ": Starts the actions of the real-time simulation of the garage.");
			pw.println(ANSI_CYAN + "\"Stop Simulation\"" + ANSI_YELLOW + ": Stops the actions of the real-time simulation of the garage.");
			pw.println(ANSI_CYAN + "\"Initialize\"" + ANSI_YELLOW + ": Imports garage data from existing file (named Data.data) or manual setup");
			pw.println(ANSI_CYAN + "\"Export\"" + ANSI_YELLOW + ": Exports garage data to existing file (named Data2.data)" + ANSI_GREEN);
		}
		
	
		// NEW CAR /////////////////////////////////////////////////////////
		else if (line.toLowerCase().equals("new car")) {
			printBlank();
			pw.println(ANSI_RESET + ANSI_YELLOW + "Please enter the location you want the car to be stored, in the format X, X, X (Levels, Rows, Columns). \nCurrent Garage Size: " + garage.levels + " Levels, " + garage.rows + " Rows, " + garage.columns + " columns." + ANSI_GREEN);
			line = br.readLine();
			
			int[] dest = {Integer.parseInt(line.split(", ")[0]) - 1, Integer.parseInt(line.split(", ")[1]) - 1, Integer.parseInt(line.split(", ")[2]) - 1};
			
			pw.println(ANSI_RESET + ANSI_YELLOW + "Please enter the name of the car, in the format 'name'" + ANSI_GREEN);
			line = br.readLine();
			
			garage.cars[dest[0]][dest[1]][dest[2]] = new Car(dest[0], dest[1], dest[2], line);
			try {
				for (int row = dest[1] - 1; row < dest[1] + 2; row++) {
					for (int column = dest[2] - 1; column < dest[2] + 2; column++) {
						garage.cars[dest[0]][row][column].calcNearCars();
					}
				}
			} catch (Exception e) {}

			pw.println(ANSI_RESET + ANSI_YELLOW + "Car stored at " + (int)(dest[0] + 1) + ", " + (int)(dest[1] + 1) + ", " + (int)(dest[2] + 1) + " with the name '" + line + "'" + ANSI_GREEN);
			return;
		}
		
		
		// GET CAR /////////////////////////////////////////////////////////
		else if (line.toLowerCase().equals("get car")) {
			printBlank();
			pw.println(ANSI_RESET + ANSI_YELLOW + "Please enter the location you want the car to be read from, in the format X, X, X (Levels, Rows, Columns). \nCurrent Garage Size: " + garage.levels + " Levels, " + garage.rows + " Rows, " + garage.columns + " columns." + ANSI_GREEN);
			line = br.readLine();
			
			int[] dest = {Integer.parseInt(line.split(", ")[0]) - 1, Integer.parseInt(line.split(", ")[1]) - 1, Integer.parseInt(line.split(", ")[2]) - 1};

			Car carSpot = garage.getCarAtSpot(dest[0], dest[1], dest[2]);
			try {
				if (!(carSpot.name.toLowerCase().equals("no car"))) {
					pw.println(ANSI_RESET + ANSI_YELLOW + "There is a car named '" + carSpot.name + "'" + ANSI_GREEN);
				} else {
					pw.println(ANSI_RESET + ANSI_YELLOW + "There is no car here." + ANSI_GREEN);
				}
			} catch (Exception e) {
				pw.println(ANSI_RESET + ANSI_YELLOW + "There is no car here." + ANSI_GREEN);
			}
			return;
		}
		
		
		// REMOVE CAR /////////////////////////////////////////////////////////
		else if (line.toLowerCase().equals("remove car")) {
			printBlank();
			pw.println(ANSI_RESET + ANSI_YELLOW + "Please enter the location you want the car to be removed from, in the format X, X, X (Levels, Rows, Columns). \nCurrent Garage Size: " + garage.levels + " Levels, " + garage.rows + " Rows, " + garage.columns + " columns." + ANSI_GREEN);
			line = br.readLine();
			
			int[] dest = {Integer.parseInt(line.split(", ")[0]) - 1, Integer.parseInt(line.split(", ")[1]) - 1, Integer.parseInt(line.split(", ")[2]) - 1};
			try {
				for (int row = dest[1] - 1; row < dest[1] + 2; row++) {
					for (int column = dest[2] - 1; column < dest[2] + 2; column++) {
						garage.cars[dest[0]][row][column].calcNearCars();
					}
				}
			} catch (Exception e) {}
			
			garage.removeCar(dest[0], dest[1], dest[2]);
			pw.println(ANSI_RESET + ANSI_YELLOW + "Removed Car!" + ANSI_GREEN);
			return;
		}
		
		
		// MOVE CAR /////////////////////////////////////////////////////////
		else if (line.toLowerCase().equals("move car")) {
			printBlank();
			pw.println(ANSI_RESET + ANSI_YELLOW + "Please enter the location you want the car to be moved to, in the format X, X, X (Levels, Rows, Columns). \nCurrent Garage Size: " + garage.levels + " Levels, " + garage.rows + " Rows, " + garage.columns + " columns." + ANSI_GREEN);
			line = br.readLine();
			
			int[] dest = {Integer.parseInt(line.split(", ")[0]) - 1, Integer.parseInt(line.split(", ")[1]) - 1, Integer.parseInt(line.split(", ")[2]) - 1};
			
			pw.println(ANSI_RESET + ANSI_YELLOW + "Please enter the location of the car you are moving, in the format X, X, X (Levels, Rows, Columns)" + ANSI_GREEN);
			line = br.readLine();
			
			int[] dest2 = {Integer.parseInt(line.split(", ")[0]) - 1, Integer.parseInt(line.split(", ")[1]) - 1, Integer.parseInt(line.split(", ")[2]) - 1};
			
			Car carSpot = garage.getCarAtSpot(dest2[0], dest2[1], dest2[2]);
			try {
				for (int row = dest[1] - 1; row < dest[1] + 2; row++) {
					for (int column = dest[2] - 1; column < dest[2] + 2; column++) {
						garage.cars[dest[0]][row][column].calcNearCars();
					}
				}
			} catch (Exception e) {}
			try {
				for (int row = dest2[1] - 1; row < dest2[1] + 2; row++) {
					for (int column = dest2[2] - 1; column < dest2[2] + 2; column++) {
						garage.cars[dest2[0]][row][column].calcNearCars();
					}
				}
			} catch (Exception e) {}
			try {
				if (carSpot.name != null) {
					pw.println(ANSI_RESET + ANSI_YELLOW + "Car moved!" + ANSI_GREEN);
					garage.moveCar(garage.getCarAtSpot(dest2[0], dest2[1], dest2[2]), dest[0], dest[1], dest[2]);
				} else {
					pw.println(ANSI_RESET + ANSI_YELLOW + "There is no car to move!" + ANSI_GREEN);
				}
			} catch (Exception e) {
				pw.println(ANSI_RESET + ANSI_YELLOW + "There is no car to move!" + ANSI_GREEN);
			} 
			return;
		}
		
		
		// INITIALIZE /////////////////////////////////////////////////////////
		else if (line.toLowerCase().equals("initialize")) {
			printBlank();
			pw.println(ANSI_RESET + ANSI_YELLOW + "How would you like to initialize? \"Manual\" or \"Import\"" + ANSI_GREEN);
			line = br.readLine();
			
			if (line.toLowerCase().equals("import")) {
				getDataFromInput();
				
				for (Car bigArray[][] : garage.cars) {
					for (Car smallArray[] : bigArray) {
						for (Car car : smallArray) {
							if (!(car.name.toLowerCase().equals("no car"))) {
								try {
									for (int row = car.spotRow - 1; row < car.spotRow + 2; row++) {
										for (int column = car.spotColumn - 1; column < car.spotColumn + 2; column++) {
											garage.cars[car.spotLevel][row][column].calcNearCars();
										}
									}
								} catch (Exception e) {}
							}
						}
					}
				}
				
				return;
			}
			
			if (line.toLowerCase().equals("manual")) {
				pw.println(ANSI_RESET + ANSI_YELLOW + "Please enter the dimensions you want the garage to be, in the format of X, X, X, X (Levels, Rows, Columns, Exits). \nCurrent Garage Size: " + garage.levels + " Levels, " + garage.rows + " Rows, " + garage.columns + " columns, " + garage.numOfExits + " exits. \nThe garage will be emptied!" + ANSI_GREEN);
				
				line = br.readLine();
				int[] dimensions = {Integer.parseInt(line.split(", ")[0]), Integer.parseInt(line.split(", ")[1]), Integer.parseInt(line.split(", ")[2]), Integer.parseInt(line.split(", ")[3])};
				garage = new ParkingGarage(dimensions[0], dimensions[1], dimensions[2], dimensions[3]);
				garage.makeAllNone();
				
				int exits = Integer.parseInt(line.split(", ")[3]);
				pw.println(ANSI_RESET + ANSI_YELLOW + "Please enter the exits you would like in this format: Level Alignment Direction. Example: 2 LEFT SOUTH" + ANSI_GREEN);
				ParkingGarageExit[] potiental = new ParkingGarageExit[exits];
				String data;
				for (int i = 0; i < exits; i++) {
					data = br.readLine();
					String[] dataSplit = data.split(" ");
					
					potiental[i] = new ParkingGarageExit(Integer.parseInt(dataSplit[0]), Alignment.valueOf(dataSplit[1]), Direction.valueOf(dataSplit[2]));
				}
				garage.initDist();
				
				pw.println(ANSI_RESET + ANSI_YELLOW + "Garage renovated!" + ANSI_GREEN);
				return;
			}
			
		}
		
		
		// EXPORT /////////////////////////////////////////////////////////
		else if (line.toLowerCase().equals("export")) {
			printBlank();
			exportDataToNewFile(new File("Data\\Data2.data"));
			return;
		}
		
		
		// GET DATA /////////////////////////////////////////////////////////
				else if (line.toLowerCase().equals("get data")) {
					pw.println("\nCars:");
					for (Car[][] listOfCars2 : garage.cars) {
						for (Car[] listOfCars : listOfCars2) {
							for (Car realCar : listOfCars) {
								if ((realCar != null))
									pw.println(realCar.toString());
							}
						}
					}
					for (int[] exitSpot : garage.exitSpots) {
						pw.println(Arrays.toString(exitSpot));
					}
					return;
				}
		
		
		// RANDOM /////////////////////////////////////////////////////////
		else if (line.toLowerCase().equals("start simulation")) {
			printBlank();
			
			pw.println(ANSI_RESET + ANSI_YELLOW + "Simulation started!" + ANSI_GREEN);
			levelCheck();
			
			randomQ = true;
			simStart = true;
			
			return;
		}
		
		else if (line.toLowerCase().equals("stop simulation")) {
			printBlank();
			randomQ = false;
			simStart = false;
			pw.println(ANSI_RESET + ANSI_YELLOW + "Simulation stopped!" + ANSI_GREEN);
			return;
		}
		
		// EXPORT /////////////////////////////////////////////////////////
		
		else if(line.toLowerCase().equals("change level")) {
			if(randomQ) {
				randomQ = false;
				myThread.interrupt();
				pw.println(ANSI_RESET + ANSI_YELLOW + "Which level would you like to navigate to? There are currently " + garage.cars.length + " levels." + ANSI_GREEN);
				level = Integer.parseInt(br.readLine());
				randomQ = true;
				
				threadMaker();
				
				return;	
					
			}
		}
		
		// UNRECOGNIZED COMMAND /////////////////////////////////////////////////////////
		else {
			printBlank();
			pw.println(ANSI_RED + "Unrecognized Command!" + ANSI_GREEN);
		}
		return;
		
		
			
	}
	
	
	/*/////////////////////////////////////////////////////////
	 * 														  /
	 * DATA MANAGEMENT (BACKGROUND)                           /
	 *														  /
	 */////////////////////////////////////////////////////////
	static void threadMaker() {
		myThread = new Thread() {
		    @Override
		    public void run() {
		        while (true) {
		            try {
		                Thread.sleep(2000);
		            } catch (InterruptedException e) {
		                break; 
		            }
		            synchronized (object) {
		                if (randomQ) {
		                    simulationManager();
		                    simStart = false;
		                    HumanReadable.update(level);
		                }
		            }
		        }
		    }
		};
		myThread.start();
	}
	
	static void backgroundManager(String line, String name, int[] dest, int[] dest2){		
		// INIT ////////////////////////////////////////////////////////////
		dest[0] = dest[0] - 1;
		dest[1] = dest[1] - 1;
		dest[2] = dest[2] - 1;
		
		// NEW CAR /////////////////////////////////////////////////////////
		if (line.toLowerCase().equals("new car")) {
			garage.cars[dest[0]][dest[1]][dest[2]] = new Car(dest[0], dest[1], dest[2], name);
			try {
				for (int row = dest[1] - 1; row < dest[1] + 2; row++) {
					for (int column = dest[2] - 1; column < dest[2] + 2; column++) {
						garage.cars[dest[0]][row][column].calcNearCars();
					}
				}
			} catch (Exception e) {}
			
			return;
		}
		
		
		// GET CAR (NOT USED) /////////////////////////////////////////////////////////
		else if (line.toLowerCase().equals("get car")) {
			@SuppressWarnings("unused")
			Car carSpot = garage.getCarAtSpot(dest[0], dest[1], dest[2]);
			return;
		}
		
		
		// REMOVE CAR /////////////////////////////////////////////////////////
		else if (line.toLowerCase().equals("remove car")) {
			garage.removeCar(dest[0], dest[1], dest[2]);
			
			try {
				for (int row = dest[1] - 1; row < dest[1] + 2; row++) {
					for (int column = dest[2] - 1; column < dest[2] + 2; column++) {
						garage.cars[dest[0]][row][column].calcNearCars();
					}
				}
			} catch (Exception e) {}
			return;
		}
		
		
		// MOVE CAR /////////////////////////////////////////////////////////
		else if (line.toLowerCase().equals("move car")) {
			Car carSpot = garage.getCarAtSpot(dest2[0], dest2[1], dest2[2]);
			try {
				if (carSpot.name != null) {
					try {
						for (int row = dest[1] - 1; row < dest[1] + 2; row++) {
							for (int column = dest[2] - 1; column < dest[2] + 2; column++) {
								garage.cars[dest[0]][row][column].calcNearCars();
							}
						}
					} catch (Exception e) {}
					try {
						for (int row = dest2[1] - 1; row < dest2[1] + 2; row++) {
							for (int column = dest2[2] - 1; column < dest2[2] + 2; column++) {
								garage.cars[dest2[0]][row][column].calcNearCars();
							}
						}
					} catch (Exception e) {}
					garage.moveCar(garage.getCarAtSpot(dest2[0], dest2[1], dest2[2]), dest[0], dest[1], dest[2]);
				} else {
					return;
				}
			} catch (Exception e) {
				return;
			} 
			return;
		}
	
		
		// INITIALIZE /////////////////////////////////////////////////////////
		else if (line.toLowerCase().equals("initialize")) {
			if (name.toLowerCase().equals("import")) {
				getDataFromInput();
				return;
			}
			if (name.toLowerCase().equals("manual")) {
				int[] dimensions = {Integer.parseInt(line.split(", ")[0] + 1), Integer.parseInt(line.split(", ")[1] + 1), Integer.parseInt(line.split(", ")[2] + 1), Integer.parseInt(line.split(", ")[3] + 1)};
				garage = new ParkingGarage(dimensions[0], dimensions[1], dimensions[2], dimensions[3]);
				garage.makeAllNone();
				return;
			}
			
		}
		
		
		// EXPORT /////////////////////////////////////////////////////////
		else if (line.toLowerCase().equals("export")) {
			exportDataToNewFile(new File("Data\\Data2.data"));
			return;
		}
	}
	
	
	/*/////////////////////////////////////////////////////////
	 * 														  /
	 * PRINT BLANK										      /
	 *														  /
	 */////////////////////////////////////////////////////////
	static void printBlank() {
		for (int i = 0; i < 1; i++) 
			pw.println(ANSI_RESET + ANSI_CYAN + ANSI_YELLOW);
			pw.println("_________________________________________________________________________");
			pw.println("");
			pw.println("");
	}
	
	
	/*/////////////////////////////////////////////////////////
	 * 														  /
	 * GET DATA FROM IMPORT									  /
	 *														  /
	 */////////////////////////////////////////////////////////
	static void getDataFromInput() {
		try {
			String data;
			BufferedReader br = new BufferedReader(new FileReader(file));
			ArrayList<String> carsNames = new ArrayList<>();
			ArrayList<Integer[]> carsPoses = new ArrayList<>();
			
			
			int levels = 0;
			int rows = 0;
			int columns = 0;
			int spaces = 0;
			
			int exits = 0;
			ParkingGarageExit[] potiental = new ParkingGarageExit[0];
			
			while (br.ready()) {
				data = br.readLine();
				
				if (data.split(": ")[0].equals("Levels")) {
					levels = Integer.parseInt(data.split(": ")[1]);
				}
				if (data.split(": ")[0].equals("Rows")) {
					rows = Integer.parseInt(data.split(": ")[1]);
				}
				if (data.split(": ")[0].equals("Columns")) {
					columns = Integer.parseInt(data.split(": ")[1]);
				}
				if (data.split(": ")[0].equals("Spaces")) {
					spaces = Integer.parseInt(data.split(": ")[1]);
				}
				if (data.split(": ")[0].equals("Exits")) {
					exits = Integer.parseInt(data.split(": ")[1]);
					potiental = new ParkingGarageExit[exits];
					for (int i = 0; i < exits; i++) {
						data = br.readLine();
						String[] dataSplit = data.split(" ");
						
						potiental[i] = new ParkingGarageExit(Integer.parseInt(dataSplit[0]), Alignment.valueOf(dataSplit[1]), Direction.valueOf(dataSplit[2]));
					}
					garage.initDist();
				}
				if (data.split(":")[0].equals("Cars")) {
					pw.println(ANSI_RESET + ANSI_YELLOW + "\nCars Inserted: ");
					while (br.ready()) {
						data = br.readLine();
						
						pw.println(data);

						Integer[] pos = {0, 0, 0};
						pos[0] = Integer.parseInt(data.split("Level: ")[1].split(",")[0]);
						pos[1] = Integer.parseInt(data.split("Row: ")[1].split(",")[0]);
						pos[2] = Integer.parseInt(data.split("Column: ")[1].split(",")[0]);
						
						String name = data.split(": ")[0];
						
						carsNames.add(name);
						carsPoses.add(pos);
						
					}
				}
			}
			
			garage = new ParkingGarage(levels, rows, columns, exits);
			garage.spaces = spaces;
			
			for (int i = 0; i < exits; i++) {
				garage.importExit(potiental[i]);
			}
			
			for (int i = 0; i < carsNames.size(); i++) {
				int[] temp = {0, 0, 0};
				for (int j = 0; j < 3; j++) {
					temp[j] = carsPoses.get(i)[j];
				}
				backgroundManager("new car", carsNames.get(i), temp, temp);
			}
			
			pw.println(ANSI_RESET + ANSI_YELLOW + "Updated: " + garage.getInfo() + ANSI_GREEN);
			br.close();
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	
	/*/////////////////////////////////////////////////////////
	 * 														  /
	 * EXPORT DATA 											  /
	 *														  /
	 */////////////////////////////////////////////////////////
	static void exportDataToNewFile(File fileDest) {
		try {
			PrintWriter filePW = new PrintWriter(fileDest);
			filePW.println("Levels: " + garage.levels);
			filePW.println("Rows: " + garage.rows);
			filePW.println("Columns: " + garage.columns);
			filePW.println("Spaces: " + garage.spaces);
			filePW.println("Exits: " + garage.numOfExits);
			
			for (ParkingGarageExit exit : garage.exits) {
				if (exit != null)
					filePW.println(exit.toString());
			}
			
			filePW.println("\nCars:");
			for (Car[][] listOfCars2 : garage.cars) {
				for (Car[] listOfCars : listOfCars2) {
					for (Car realCar : listOfCars) {
						if ((!(realCar.name.toLowerCase().equals("no car")) && (realCar != null)))
							filePW.println(realCar.toString());
					}
				}
			}

			filePW.close();
			pw.println(ANSI_RESET + ANSI_YELLOW + "Data exported to: \"" + fileDest + "\"" + ANSI_GREEN);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	
	/*/////////////////////////////////////////////////////////
	 * 														  /
	 * Random Manager 									      /
	 *														  /
	 */////////////////////////////////////////////////////////
	static int randomManager() {
		if (randomQ) {
			return new Random().nextInt(10);
		}
		return 0;
	}
}


/*
 * Weird Work around for Dual Input and Output
 */
class MultiPrintWriter extends PrintWriter {
	final PrintWriter writer1;
	final PrintWriter writer2;

	public MultiPrintWriter(PrintWriter writer1, PrintWriter writer2) {
		super(new OutputStream() {
			@Override
			public void write(int b) {
				// Do nothing, we don't use this output stream directly.
			}
		});

		this.writer1 = writer1;
		this.writer2 = writer2;
	}

	@Override
    public void println(String s) {
        writer1.println(s);
    }
	
	@Override
    public void print(String s) {
        writer1.print(s);

    }
}