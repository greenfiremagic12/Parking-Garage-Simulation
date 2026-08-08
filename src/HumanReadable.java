import java.util.ArrayList;
import java.util.Arrays;

public class HumanReadable extends Main{

	public static String[][] numberChars = {
			{ANSI_RESET + ANSI_WHITE + " _                        _ "},
			{ANSI_RESET + ANSI_WHITE + "| |                      | |"},
			{ANSI_RESET + ANSI_WHITE + "| |      ___ __   __ ___ | |"},
			{ANSI_RESET + ANSI_WHITE + "| |     / _ \\\\ \\ / // _ \\| |"},
			{ANSI_RESET + ANSI_WHITE + "| |____|  __/ \\ V /|  __/| |"},
			{ANSI_RESET + ANSI_WHITE + "|______|\\___|  \\_/  \\___||_|"}                            
	};
	public static String[][][] numberNoChars = {
			{{ANSI_RESET + ANSI_CYAN + "   ___   "},
			     {ANSI_RESET + ANSI_CYAN + "  / _ \\  "},
				 {ANSI_RESET + ANSI_CYAN + " | | | | "},
				 {ANSI_RESET + ANSI_CYAN + " | | | | "},
				 {ANSI_RESET + ANSI_CYAN + " | | | | "},
				 {ANSI_RESET + ANSI_CYAN + "  \\___/  "}},
			
			{{ANSI_RESET + ANSI_CYAN + "  __   "},
			 {ANSI_RESET + ANSI_CYAN + " /_ |  "},
			 {ANSI_RESET + ANSI_CYAN + "  | |  "},
			 {ANSI_RESET + ANSI_CYAN + "  | |  "},
			 {ANSI_RESET + ANSI_CYAN + "  | |  "},
			 {ANSI_RESET + ANSI_CYAN + "  |_|  "}},

			{{ANSI_RESET + ANSI_CYAN + "  ___    "},
		     {ANSI_RESET + ANSI_CYAN + " |__ \\   "},
			 {ANSI_RESET + ANSI_CYAN + "    ) |  "},
			 {ANSI_RESET + ANSI_CYAN + "   / /   "},
			 {ANSI_RESET + ANSI_CYAN + "  / /_   "},
			 {ANSI_RESET + ANSI_CYAN + " |____|  "}},
			
			{{ANSI_RESET + ANSI_CYAN + "  ____   "},
			 {ANSI_RESET + ANSI_CYAN + " |___ \\  "},
			 {ANSI_RESET + ANSI_CYAN + "   __) | "},
			 {ANSI_RESET + ANSI_CYAN + "  |__ <  "},
			 {ANSI_RESET + ANSI_CYAN + "  ___) | "},
			 {ANSI_RESET + ANSI_CYAN + " |____/  "}},
			
			{{ANSI_RESET + ANSI_CYAN + "  _  _   "},
		     {ANSI_RESET + ANSI_CYAN + " | || |  "},
			 {ANSI_RESET + ANSI_CYAN + " | || |_ "},
			 {ANSI_RESET + ANSI_CYAN + " |__   _|"},
			 {ANSI_RESET + ANSI_CYAN + "    | |  "},
			 {ANSI_RESET + ANSI_CYAN + "    |_|  "}},
			
			{{ANSI_RESET + ANSI_CYAN + "  _____  "},
		     {ANSI_RESET + ANSI_CYAN + " | ____| "},
			 {ANSI_RESET + ANSI_CYAN + " | |__   "},
			 {ANSI_RESET + ANSI_CYAN + " |___ \\  "},
			 {ANSI_RESET + ANSI_CYAN + "  ___) | "},
			 {ANSI_RESET + ANSI_CYAN + " |____/  "}},
			 
			{{ANSI_RESET + ANSI_CYAN + "    __   "},
		     {ANSI_RESET + ANSI_CYAN + "   / /   "},
			 {ANSI_RESET + ANSI_CYAN + "  / /_   "},
			 {ANSI_RESET + ANSI_CYAN + " | '_ \\  "},
			 {ANSI_RESET + ANSI_CYAN + " | (_) | "},
			 {ANSI_RESET + ANSI_CYAN + "  \\___/  "}},
			
			{{ANSI_RESET + ANSI_CYAN + "  ______ "},
		     {ANSI_RESET + ANSI_CYAN + " |____  |"},
			 {ANSI_RESET + ANSI_CYAN + "     / / "},
			 {ANSI_RESET + ANSI_CYAN + "    / /  "},
			 {ANSI_RESET + ANSI_CYAN + "   / /   "},
			 {ANSI_RESET + ANSI_CYAN + "  /_/    "}},
			
			{{ANSI_RESET + ANSI_CYAN + "   ___   "},
		     {ANSI_RESET + ANSI_CYAN + "  / _ \\  "},
			 {ANSI_RESET + ANSI_CYAN + " | (_) | "},
			 {ANSI_RESET + ANSI_CYAN + "  > _ <  "},
			 {ANSI_RESET + ANSI_CYAN + " | (_) | "},
			 {ANSI_RESET + ANSI_CYAN + "  \\___/  "}},
			
			{{ANSI_RESET + ANSI_CYAN + "   ___   "},
			{ANSI_RESET + ANSI_CYAN + "  / _ \\  "},
			{ANSI_RESET + ANSI_CYAN + " | (_) | "},
			{ANSI_RESET + ANSI_CYAN + "  \\__, | "},
			{ANSI_RESET + ANSI_CYAN + "    / /  "},
			{ANSI_RESET + ANSI_CYAN + "   /_/   "}}
	};
	
	public static String[][][][] totalViewableInterface = new String[garage.cars.length][garage.cars[0].length][garage.cars[0][0].length][4];
	
	public static void printBigLevel(int level) {
		ArrayList<Integer> nums = new ArrayList<>();
		while (level >= 10) {
			nums.add(0, level % 10);
			level /= 10;
		}
		nums.add(0, level);
		
		ArrayList<String> toBe = new ArrayList<>();
		for (int i = 0; i < 6; i++) {
			toBe.add("");
		}
		for (int num : nums) {
			for (int i = 0; i < 6; i++) {
				String temp = toBe.get(i) + numberNoChars[num][i][0];
				toBe.remove(i);
				toBe.add(i, temp);
			}
		}
		
		for (int i = 0; i < 6; i++) {
			try {
				pw.println(numberChars[i][0] + "   " + toBe.get(i)); 
			} catch (Exception e) {}
			
		}
	}

	public static void update(int level) {
		pw.println(ANSI_RESET + ANSI_CYAN + ANSI_WHITE);
		pw.println("_________________________________________________________________________");
		pw.println("");
		pw.println("");
		printBigLevel(level);
		level--;
		
		pw.println("\n");
		
		for (int i = 0; i < totalViewableInterface.length; i++) {
			for (int j = 0; j < totalViewableInterface[0].length; j++) {
				for (int k = 0; k < totalViewableInterface[0][0].length; k++) {
					String[] temp = spotCreator(garage.cars[i][j][k]);
					for (int l = 0; l < 4; l++) {
						totalViewableInterface[i][j][k][l] = temp[l];
					}
				}
			}
		}
		
		for (int i = 0; i < totalViewableInterface[0].length; i++) {
			String[] printable = new String[] {"a", "a", "a", "a"};
			for (int j = 0; j < totalViewableInterface[0][0].length; j++) {
				for (int k = 0; k < totalViewableInterface[0][0][0].length; k++) {
					printable[k] += totalViewableInterface[level][i][j][k];
				}
			}
			for (int j = 0; j < 4; j++) {
				printable[j] = printable[j].split("a")[1];
				pw.println(printable[j]);
			}
		}
	}
	
	public static String[] spotCreator(Car car) {
		int[] dest = {car.spotLevel, car.spotRow, car.spotColumn};
		
		String[] spot = new String[4];
		spot[0] = ANSI_RESET + ANSI_WHITE + "------------*";
		spot[3] = ANSI_RESET + ANSI_WHITE + "------------*";
		
		spot[1] = "[" + ANSI_RESET + ANSI_CYAN + ((int)dest[0] + 1) + ANSI_RESET + ANSI_WHITE +  ", " + ANSI_RESET + ANSI_CYAN + ((int)dest[1] + 1)+ ANSI_RESET + ANSI_WHITE + ", " + ANSI_RESET + ANSI_CYAN + ((int)dest[2] + 1) + ANSI_RESET + ANSI_WHITE + "]";
		int len = 66 - spot[1].length();
		for (int i = 0; i < len; i++) {
			spot[1] += " ";
		}
		spot[1] += "|"; 
		if (car.name.toLowerCase().equals("no car")) {
			spot[2] = ANSI_RESET + ANSI_GREEN + "Empty       " + ANSI_RESET + ANSI_WHITE + "|";
		} else {
			spot[2] = ANSI_RESET + ANSI_RED + "Occupied    " + ANSI_RESET + ANSI_WHITE + "|";
		}
		return spot;
	}
}