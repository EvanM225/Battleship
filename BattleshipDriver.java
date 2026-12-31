// 5/30/2023
//Driver program for BattleShipAssigner class & ComputerBattleShipAssigner class. Allows for the game to be run properly.

import java.util.*;

public class BattleshipDriver{
	public static void main(String[] args){
		//Creating variables
		Scanner sc = new Scanner(System.in);
		Random rn = new Random();
		String[][] possibleCoords = new String[10][10], map = new String[10][10], mapCoords = new String[10][10];
		String[] airCraft = new String[5], battleShip = new String[4], destroyer = new String[3];
		String[] submarine = new String[3], patrolBoat = new String[2], takenShipCoords = new String[17];
		String[] compAirCraft = new String[5], compBattleShip = new String[4], compDestroyer = new String[3];
		String[] compSubmarine = new String[3], compPatrolBoat = new String[2];
		String[] attackCoordsUsed = new String[100], compAttackCoordsUsed = new String[100], compCompletedShipCoords = new String[17];
		char[] letters = {'A', 'B','C','D','E','F','G','H','I','J'};
		int counterNumber = 1, counterAttack = 0, choice, rand1, rand2, counterAttack2 = 0;
		boolean[] usedarray = {false, false, false, false, false, false, false, false, false, false};
		boolean[] c4Array = {false, false, false, false, false, false, false, false, false, false};

		//Printing out the rules / how to play the game
		System.out.println("For this version of battleship you enter the starting coords of a ship type by entering the Letter\nthen" +
		" number (Goes from A1 - J10 (10x10 map)). You will then be able to select an endpoint from 4 directions\n(no diagonals" +
		" and only valid directions will be given as an option. This is done for all ships.\nOnce this is completed the computer" +
		" will choose its ships and you will be given 5 options.\n1 for seeing a map of your ship as well as their coords," +
		" another to show where you have hit or missed,\none to attack, and one to see any sunken ships (both you and the computer)." +
		" O will repesent an empty space\nR will represent that a ship has been hit, W means miss, and S represents a ship.");

		//For loop -- filling in values for attackCoordsUsed and compAttackCoordsUsed to not be null
		//to avoid an error later.
		for (int i = 0; i < attackCoordsUsed.length; i++){
			attackCoordsUsed[i] = "0";
			compAttackCoordsUsed[i] = "0";
		}

		//For loop -- filling in values for takenShipCoords and compCompletedShipCoords to not be null
		//to avoid an error later.
		for (int i = 0; i < takenShipCoords.length; i++){
			takenShipCoords[i] = "0";
			compCompletedShipCoords[i] = "0";
		}

		//For loop -- filling in possible with all the possible coords of a 10x10 map (A1 - J10)
		for (int i = 0; i < possibleCoords.length; i++){
			for (int j = 0; j < possibleCoords[i].length; j++){
				possibleCoords[i][j] = letters[i] + "," + counterNumber;
				counterNumber++;
			}
			counterNumber = 1;
		}

		//For loop -- filling in map and mapCoords to be O to represent a open/unused coordinate
		for (int i = 0; i < map.length; i++){
			for (int j = 0; j < map[i].length; j++){
				map[i][j] = "O";
				mapCoords[i][j] = "O";
			}
		}

		//Creating objects for player
		BattleShipAssigner BSA1 = new BattleShipAssigner("Carrier", 5);
		BattleShipAssigner BSA2 = new BattleShipAssigner("BattleShip", 4);
        BattleShipAssigner BSA3 = new BattleShipAssigner("Destroyer", 3);
		BattleShipAssigner BSA4 = new BattleShipAssigner("Submarine", 3);
		BattleShipAssigner BSA5 = new BattleShipAssigner("Patrol Boat", 2);

		airCraft = BSA1.assignStart(possibleCoords, letters, takenShipCoords, sc);

		int shipCounter = 0;

		System.out.println("\nThe coords of your ship are: ");
		//For loop -- adding takenShipCoords to contain the coords of the airCraft
		for (int i = 0; i < airCraft.length; i++){
			takenShipCoords[shipCounter] = airCraft[i];
			System.out.print(airCraft[i] + " ");
			shipCounter++;
		}
		map = mapUpdateShips(possibleCoords, map, airCraft);
		battleShip = BSA2.assignStart(possibleCoords, letters, takenShipCoords, sc);

		System.out.println("\nThe coords of your ship are: ");
		//For loop -- adding takenShipCoords to contain the coords of the battleShip
		for (int i = 0; i < battleShip.length; i++){
			takenShipCoords[shipCounter] = battleShip[i];
			System.out.print(battleShip[i] + " ");
			shipCounter++;
		}
		map = mapUpdateShips(possibleCoords, map, battleShip);
		destroyer = BSA3.assignStart(possibleCoords, letters, takenShipCoords, sc);

		System.out.println("\nThe coords of your ship are: ");
		//For loop -- adding takenShipCoords to contain the coords of the destroyer
		for (int i = 0; i < destroyer.length; i++){
			takenShipCoords[shipCounter] = destroyer[i];
			System.out.print(destroyer[i] + " ");
			shipCounter++;
		}
		map = mapUpdateShips(possibleCoords, map, destroyer);
		submarine = BSA4.assignStart(possibleCoords, letters, takenShipCoords, sc);

		System.out.println("\nThe coords of your ship are: ");
		//For loop -- adding takenShipCoords to contain the coords of the submarine
		for (int i = 0; i < submarine.length; i++){
			takenShipCoords[shipCounter] = submarine[i];
			System.out.print(submarine[i] + " ");
			shipCounter++;
		}
		map = mapUpdateShips(possibleCoords, map, submarine);
		patrolBoat = BSA5.assignStart(possibleCoords, letters, takenShipCoords, sc);

		System.out.println("\nThe coords of your ship are: ");
		//For loop -- adding takenShipCoords to contain the coords of the patrolBoat
		for (int i = 0; i < patrolBoat.length; i++){
			takenShipCoords[shipCounter] = patrolBoat[i];
			System.out.print(patrolBoat[i] + " ");
			shipCounter++;
		}
		map = mapUpdateShips(possibleCoords, map, patrolBoat);

		//Creating objects for the computers ships
		ComputerBattleShipAssigner CBSA1 = new ComputerBattleShipAssigner(5, letters);
		ComputerBattleShipAssigner CBSA2 = new ComputerBattleShipAssigner(4, letters);
		ComputerBattleShipAssigner CBSA3 = new ComputerBattleShipAssigner(3, letters);
		ComputerBattleShipAssigner CBSA4 = new ComputerBattleShipAssigner(3, letters);
		ComputerBattleShipAssigner CBSA5 = new ComputerBattleShipAssigner(2, letters);

		int shipCounter2 = 0;

		compAirCraft = (CBSA1.assignValues(compCompletedShipCoords, possibleCoords));
		//For loop -- adding compCompletedShipCoords to contain the coords of the compAirCraft
		for (int i = 0; i < 5; i++){
			compCompletedShipCoords[shipCounter2] = compAirCraft[i];
			shipCounter2++;
		}

		compBattleShip = (CBSA2.assignValues(compCompletedShipCoords, possibleCoords));
		//For loop -- adding compCompletedShipCoords to contain the coords of the compBattleShip
		for (int i = 0; i < 4; i++){
			compCompletedShipCoords[shipCounter2] = compBattleShip[i];
			shipCounter2++;
		}

		compDestroyer = (CBSA3.assignValues(compCompletedShipCoords, possibleCoords));
		//For loop -- adding compCompletedShipCoords to contain the coords of the compDestroyer
		for (int i = 0; i < 3; i++){
			compCompletedShipCoords[shipCounter2] = compDestroyer[i];
			shipCounter2++;
		}

		compSubmarine = (CBSA4.assignValues(compCompletedShipCoords, possibleCoords));
		//For loop -- adding compCompletedShipCoords to contain the coords of the compSubmarine
		for (int i = 0; i < 3; i++){
			compCompletedShipCoords[shipCounter2] = compSubmarine[i];
			shipCounter2++;
		}

		compPatrolBoat = (CBSA5.assignValues(compCompletedShipCoords, possibleCoords));

		//For loop -- adding compCompletedShipCoords to contain the coords of the compPatrolBoat
		for (int i = 0; i < 2; i++){
			compCompletedShipCoords[shipCounter2] = compPatrolBoat[i];
			shipCounter2++;
		}
	do{
		System.out.println("\n\n\t1. See ship locations\n\t2. See coords hit/missed\n\t3. Attack\n\t4. See all ships that have sunk" +
		"\n\t5. Quit");
		System.out.print("What do you want to do? ");
		choice = validation(sc.nextInt(), sc);

		//if else if statement -- doing different things depending on what value the choice is.
		if (choice == 1){
			displayMapShip(map, letters);
		}
		else if (choice == 2){
			displayMapCoords(mapCoords, letters);
		}
		else if (choice == 3){
			//Gathering User info -- where they want to attack at & validate
			System.out.print("Where do you want to attack? (enter Letter then number) ");
			String attackCoords = attackCoordValidation((sc.nextLine().toUpperCase() + "," + sc.nextLine()), possibleCoords, attackCoordsUsed, sc);

			attackCoordsUsed[counterAttack] = attackCoords;
			counterAttack++;

			mapCoords = mapCoordsUpdate(compCompletedShipCoords, mapCoords, attackCoords, letters);

			rand1 = rn.nextInt(10);
			rand2 = rn.nextInt(10) +1;

			String compAttackCoords = validation((letters[rand1] + "," + rand2), compAttackCoordsUsed, letters ,rn);
			compAttackCoordsUsed[counterAttack2] = compAttackCoords;

			System.out.println("\n\n\t The computer attacked at " + compAttackCoordsUsed[counterAttack2]);
			counterAttack2++;

			usedarray = isSunk(attackCoordsUsed, compCompletedShipCoords, compAttackCoordsUsed, takenShipCoords, usedarray[0], usedarray[1], usedarray[2], usedarray[3], usedarray[4], usedarray[5], usedarray[6], usedarray[7], usedarray[8], usedarray[9]);
		}
		else if (choice == 4){
			isSunk(attackCoordsUsed, compCompletedShipCoords, compAttackCoordsUsed, takenShipCoords, c4Array[0], c4Array[1], c4Array[2], c4Array[3], c4Array[4], c4Array[5], c4Array[6], c4Array[7], c4Array[8], c4Array[9]);
		}
		else{
			System.out.println("\n\tThanks for playing");
			System.exit(0);
		}
	}while (choice != 5);


	}
	//The method accepts 2 2d String Arrays and 1 1d String array & changes the map to display S whenever the
	//shipCoords match the possibleCoords. Map is then returned.
	public static String[][] mapUpdateShips(String[][] possibleCoords, String[][] map, String[] shipCoords){
		//For loop -- for every shipCoord value it will see if it matched a possibleCoord value. If it does then S is added
		//to the map to represent a ship placement.
		for (int i = 0; i < possibleCoords.length; i++){
			for (int j = 0; j < possibleCoords[i].length; j++){
				for (int k = 0; k < shipCoords.length; k++){
					if (shipCoords[k].equalsIgnoreCase(possibleCoords[i][j])){
						map[i][j] = "S";
					}
				}
			}
		}
		return map;
	}
	//The method accepts 2 2d String arrays, 1 1d String array, and a 1d char array. It will use this to display R or W
	//for an attack location to represent if it was hit or missed the comps ship when the user attacks. mapCoords is then returned.
	public static String[][] mapCoordsUpdate(String[] compShipCoords, String[][] mapCoords, String attackCoords, char[] letters){

		String[] coordsArray = attackCoords.split(",");

		int coordsNum = Integer.parseInt(coordsArray[1]), letterPos = 0;
		char[] coordLet = coordsArray[0].toCharArray();

		//For loop -- determining the letter position to use later
		for (int i = 0; i < letters.length; i++){
			if (coordLet[0] == letters[i])
				letterPos = i;
		}

		//For loop -- when the attack coords equal the compShipCoords it will display R and return the mapCoords.
		//Otherwise it will display W.
		for (int i = 0; i < compShipCoords.length; i++){
			for (int j = 0; j < compShipCoords.length; j++){
				if (attackCoords.equalsIgnoreCase(compShipCoords[i])){
					mapCoords[letterPos][coordsNum-1] = "R";
					return mapCoords;
				}
				else{
					mapCoords[letterPos][coordsNum-1] = "W";
				}
			}
		}
		return mapCoords;
	}
	//The method accepts a 2d String array and a 1d char array. It uses these to display the map of ships.
	public static void displayMapShip(String[][] map, char[] letters){
		System.out.println("\n   1 2 3 4 5 6 7 8 9 10");
		//For loops -- displaying each value of the map to show the user where their ships are.
		for (int i = 0; i < map.length; i++){
			System.out.print(letters[i] + "  ");
			for (int j = 0; j < map[i].length; j++){
				System.out.print(map[i][j] + " ");
			}
			System.out.println();
		}
	}
	//The method acccepts a 2d String array and a 1d char array. It uses these to display where the user has attacked (whether hit or miss)
	public static void displayMapCoords(String[][] mapCoords, char[] letters){
		System.out.println("\n   1 2 3 4 5 6 7 8 9 10");
		//For loops -- displaying O, W, or R for each coord of the board to show where there is open space, a miss, or a hit.
		for (int i = 0; i < mapCoords.length; i++){
			System.out.print(letters[i] + "  ");
			for (int j = 0; j < mapCoords[i].length; j++){
				System.out.print(mapCoords[i][j] + " ");
			}
			System.out.println();
		}
	}
	//The method accepts an int and Scanner to validate that num is between 1 and 5. If not then the user will be asked to change it.
	//Num is then returned.
	public static int validation(int num, Scanner sc){
		//while loop -- validating that num is between 1 and 5
		while (num < 1 || num > 5){
			System.out.print("\n\tEnter a number between 1 and 5 ");
			num = sc.nextInt();
		}
		sc.nextLine();
		return num;
	}
	//The method accepts a 1 2d and 1d String arrays, a String, and Scanner. It uses this to validate that the attackCoords
	//used have not been used before. attackCoord is then returned.
	public static String attackCoordValidation(String attackCoord, String[][] possibleCoords, String[] attackCoordsUsed, Scanner sc){

	attackCoord = validation(attackCoord, possibleCoords, sc);

	//for loop/if statement -- seeing is the attackCoords equal any of the attackCoords already used. If they do then
	//the user is asked to enter a new one and it is validated. once it works then attackCoord is returned.
	for (int i = 0; i < attackCoordsUsed.length; i++){
		if (attackCoord.equalsIgnoreCase(attackCoordsUsed[i])){
			System.out.print("\n\tThis coordinate has already been used. Enter a new one (Letter then number) ");
			attackCoord = validation((sc.nextLine().toUpperCase() + "," + sc.nextLine()), possibleCoords, sc);
			attackCoord = attackCoordValidation(attackCoord, possibleCoords, attackCoordsUsed, sc);
			return attackCoord;
		}
	}

	return attackCoord;
	}
	//The method accepts a String and a 2d String array as well as Scanner. It makes sure that the coord given is a possibleCoord
	//based off the map. If not then the user is asked to re-enter the coord and is re-validated. coord is then returned.
	public static String validation(String coord, String[][] possibleCoords, Scanner sc){

		//For loops -- seeeing is coord equals any of the possibleCoord and returning coord if it does.
		for (int i = 0; i < possibleCoords.length; i++){
			for (int j = 0; j < possibleCoords[i].length; j++){
				if (coord.equalsIgnoreCase(possibleCoords[i][j])){
					return coord;
				}
			}
		}
			System.out.print("\n\tThe cords did not match anything on the board (Letter then number) ");
			coord = validation((sc.nextLine().toUpperCase() + "," + sc.nextLine()), possibleCoords, sc);

		return coord;
	}
	//The method accepts 4 1d String Arrays and 10 booleans. It uses this to count how many times a ship has been attacked to determine
	//if it has been sunk. If any side sinks all 5 ships then they win. The booleans are used to only display the sunk message once
	//when not choosing choice 4.
	public static boolean[] isSunk(String[] attackCoordsUsed, String[] compCompletedShipCoords, String[] compAttackCoordsUsed, String[] takenShipCoords, boolean used1, boolean used2, boolean used3, boolean used4, boolean used5, boolean used6, boolean used7, boolean used8, boolean used9, boolean used10){
		//Declaring Variables
		int counter1 = 0, counter2 = 0, counter3 = 0, counter4 = 0, counter5 = 0, counter6 = 0, counter7 = 0, counter8 = 0;
		int counter9 = 0, counter10 = 0, counter11 = 0, counter12 = 0, counterNone = 0;
		boolean[] usedArray = new boolean[10];

		//For loops -- used for the if statements to compare attackCoordsUsed or compAttackCoordsUsed at J to copCompletedShipCoords
		//or takenShipCoords at i.
		for (int i = 0; i < compCompletedShipCoords.length; i++){
			for (int j = 0; j < attackCoordsUsed.length; j++){
				//If statements -- when a certain i condition is met as well as attackCoords being equal to ship coords it will
				//add one to a counter specific to each if statement.
				if (i >= 0 && i < 5 && attackCoordsUsed[j].equalsIgnoreCase(compCompletedShipCoords[i]))
					counter1++;
				if (i >= 0 && i < 5 && compAttackCoordsUsed[j].equalsIgnoreCase(takenShipCoords[i]))
					counter6++;
				if (i >= 5 && i < 9 && attackCoordsUsed[j].equalsIgnoreCase(compCompletedShipCoords[i]))
					counter2++;
				if (i >= 5 && i < 9 && compAttackCoordsUsed[j].equalsIgnoreCase(takenShipCoords[i]))
					counter7++;
				if (i >= 9 && i < 12 && attackCoordsUsed[j].equalsIgnoreCase(compCompletedShipCoords[i]))
					counter3++;
				if (i >= 9 && i < 12 && compAttackCoordsUsed[j].equalsIgnoreCase(takenShipCoords[i]))
					counter8++;
				if (i >= 12 && i < 15 && attackCoordsUsed[j].equalsIgnoreCase(compCompletedShipCoords[i]))
					counter4++;
				if (i >= 12 && i < 15 && compAttackCoordsUsed[j].equalsIgnoreCase(takenShipCoords[i]))
					counter9++;
				if (i >= 15 && i < 17 && attackCoordsUsed[j].equalsIgnoreCase(compCompletedShipCoords[i]))
					counter5++;
				if (i >= 15 && i < 17 && compAttackCoordsUsed[j].equalsIgnoreCase(takenShipCoords[i]))
					counter10++;
			}
		}
		//If else ifstatements -- when a counter equals 5 and the boolean value is false it will display when a ship has been sunk.
		//Else if is used to continue adding to counter but not displaying a message
		if (counter1 == 5 && used1 == false){
			System.out.println("\n\t\tYou have sunk the computers Carrier");
			counter11++;
			counterNone++;
			usedArray[0] = true;
		}else if (counter1  == 5){
			counter11++;
			counterNone++;
		}if (counter6 == 5 && used2 == false){
			System.out.println("\n\t\tThe computer has sunk your Carrier");
			counter12++;
			counterNone++;
			usedArray[1] = true;
		}else if (counter6 == 5){
			counter12++;
			counterNone++;
		}if (counter2 == 4 && used3 == false){
			System.out.println("\n\t\tYou have sunk the computers BattleShip");
			counter11++;
			counterNone++;
			usedArray[2] = true;
		}else if (counter2 == 4){
			counter11++;
			counterNone++;
		}if (counter7 == 4 && used4 == false){
			System.out.println("\n\t\tThe computer has sunk your BattleShip");
			counter12++;
			counterNone++;
			usedArray[3] = true;
		}else if (counter7 == 4){
			counter12++;
			counterNone++;
		}if (counter3 == 3 && used5 == false){
			System.out.println("\n\t\tYou have sunk the computers Destroyer");
			counter11++;
			counterNone++;
			usedArray[4] = true;
		}else if (counter3  == 3){
			counter11++;
			counterNone++;
		}if (counter8 == 3 && used6 == false){
			System.out.println("\n\t\tThe computer has sunk your Destroyer");
			counter12++;
			counterNone++;
			usedArray[5] = true;
		}else if (counter8 == 3){
			counter12++;
			counterNone++;
		}if (counter4 == 3 && used7 == false){
			System.out.println("\n\t\tYou have sunk the computers Submarine");
			counter11++;
			counterNone++;
			usedArray[6] = true;
		}else if (counter4 == 3){
			counter11++;
			counterNone++;
		}if (counter9 == 3 && used8 == false){
			System.out.println("\n\t\tThe computer has sunk your Submarine");
			counter12++;
			counterNone++;
			usedArray[7] = true;
		}else if (counter9  == 3){
			counter12++;
			counterNone++;
		}if (counter5 == 2 && used9 == false){
			System.out.println("\n\t\tYou have sunk the computers Patrol Boat");
			counter11++;
			counterNone++;
			usedArray[8] = true;
		}else if (counter5 == 2){
			counter11++;
			counterNone++;
		}if (counter10 == 2 && used10 == false){
			System.out.println("\n\t\tThe computer has sunk your Patrol Boat");
			counter12++;
			counterNone++;
			usedArray[9] = true;
		}else if (counter10 == 2){
			counter12++;
			counterNone++;
		}if (counterNone == 0)
			System.out.println("\n\n\tNo ships have been sunk");

		//If else if statement -- when a counter hits 5 either the player or computer wins and the program exits.
		if (counter11 == 5){
			System.out.println("\n\n\tCongratulations, you sunk all the computers ships and have won the game!");
			System.exit(0);
		}else if (counter12 == 5){
			System.out.println("\n\n\tThe computer won the game, better luck next time!");
			System.exit(0);
		}

		return usedArray;
	}
	//The method accepts a String, 1d String Array, a 1d Char Array, and a random object. It uses this to check that the computers
	//attack coord is not equal to one it already used. If it is then it randomly generates a new coord to use.
	//attackCoord is then returned.
	public static String validation(String attackCoord, String[] compAttackCoordsUsed, char[] letters, Random rn){
		//Declaring Variables
		int rand1, rand2;

		//For loop -- checking to see if attackCoord equals any of the computers used attack coords. If it does then it will randomly
		//generate a new one and re-validate.
		for (int i = 0; i < compAttackCoordsUsed.length; i++){
			if (attackCoord.equalsIgnoreCase(compAttackCoordsUsed[i])){
				rand1 = rn.nextInt(10);
				rand2 = rn.nextInt(10) +1;

				attackCoord = validation((letters[rand1] + "," + rand2), compAttackCoordsUsed, letters, rn);
				return attackCoord;
			}
		}

		return attackCoord;
	}
}
