// 5/30/2023
// Class program for BattleShipDriver It asks a user for the start value and the user chooses an endpoint. If it works then
//it will use the endpoint given to get all the coordinates for that ship. this is given to the driver to be used.

import java.util.*;

public class BattleShipAssigner{

	//Declaring Instance Variables
	private String ship;
	private int length;

	//Constructor
	public BattleShipAssigner(String sc, int l){
		ship = sc;
		length = l;
	}
	//The method accepts a 2d String arrya, 1d char Array, 1d String array and scanner. This will ask the user to enter
	//a starting position for a ship and then validate it. If it is valid then it moves onto the validPositions method.
	//allCoords is then returned.
	public String[] assignStart(String[][] possibleCoords, char[] letters, String[] takenShipCoords, Scanner sc){
		System.out.print("\n\nWhat is the starting position of the " + ship + " (First input is Letter. Second is number.) ");
		String sPosLet = sc.nextLine().toUpperCase();
		String sPosNum = sc.nextLine();

		String coords = sPosLet + "," + sPosNum;
		coords = validation(coords, possibleCoords, takenShipCoords, sc);

		String[] allCoords = validPositions(coords, length, possibleCoords, letters, takenShipCoords, sc);

		return allCoords;
	}

	//The method accepts a String as well as 1d/2d String array and Scanner. It will validate that the given coords are valid.
	//If not then the user will be asked to enter new coords and recursion is used to re-validate. Otherwise it will see if the startcoord
	//matched any point of another ship and the user will be asked to change their start coord. coords is then returned.
	public static String validation(String coords, String[][] possibleCoords, String[] takenShipCoords, Scanner sc){
		//Declaring Variables
		boolean isValid = true;
		String coordsLet = "", coordsNum = "";

		//For loops -- seeing if coords equals any of the vslues of possibleCoords. If it does then the user wlll be told that it is
		//valid and sets isValid to false.
		for (int i = 0; i < possibleCoords.length; i++){
			for (int j = 0; j < possibleCoords[i].length; j++){
				if (coords.equalsIgnoreCase(possibleCoords[i][j])){
					System.out.println("\n\tThe coords are on the board");
					isValid = false;
				}
			}
		}
		//When isValid is true then the user will be asked to enter new starting coords and it will use recursion to re-validate.
		if (isValid){
			System.out.print("\n\tThe cords did not match anything on the board(enter new value) ");
			coordsLet = sc.nextLine().toUpperCase();
			coordsNum = sc.nextLine();

			coords = coordsLet + "," + coordsNum;
			coords = validation(coords, possibleCoords, takenShipCoords, sc);
		}
		//For loop -- seeing if the coords given match any of the already used ship values. If it does then the user will be asked
		//to re-enter their starting coords and uses recurion to re-validate it.
		for (int i = 0; i < takenShipCoords.length; i++){
			if (coords.equalsIgnoreCase(takenShipCoords[i])){
				System.out.print("\n\tThis point intersects another ship, Re-enter a new value (Letter then number) ");
				coordsLet = sc.nextLine().toUpperCase();
				coordsNum = sc.nextLine();

				coords = coordsLet + "," + coordsNum;
				coords = validation(coords, possibleCoords, takenShipCoords, sc);
			}
		}
		return coords;
	}
	//The method accepts a String, int, 2d and 1d String arrays, a 1d char array, and Scanner. It will use this to find a valid endpoint
	//for the starting position given. The user will then be asked to give a choice of the endpoint they want to do.
	//This is sent to a validation to make sure it does not intersect any ship (for endpoint and all ship coords). NewShipCoords
	//is then returned.
	public String[] validPositions(String coords, int length, String[][] validCoords, char[] letters, String[] takenShipCoords, Scanner sc){
		String[] coordsArray = coords.split(",");
		int coordsNum = Integer.parseInt(coordsArray[1]);
		char[] coordLet = coordsArray[0].toCharArray();
		String[] possibleCoords = new String[4];
		String[] newShipCoords = new String[length];
		int[] invalidNum = new int[4];
		int letterPos = 0, counter = length;

		System.out.print("\nChoose an endpoint: ");

		//If else statement -- used to determine if the given start coord can go right (Ex. E5 -> E9)
		//If not then possibleCoords[0] will be set to X and invalidNum[0] is set to 0 to avoid it causing an error
		if (coordsNum + length <= 10){
			System.out.print(coordsArray[0] + (coordsNum + length -1) + "(0) ");
			possibleCoords[0] = coordsArray[0] + "," + (coordsNum + length -1);
			invalidNum[0] = -1;
		}
		else{
			possibleCoords[0] = "X";
			invalidNum[0] = 0;
		}

		//If else statement -- used to determine if the given start coord can go left (Ex. E5 -> E1)
		//If not then possibleCoords[1] will be set to X and invalidNum[1] is set to 0 to avoid it causing an error
		if (coordsNum - length +1 > 0){
			System.out.print(coordsArray[0] + ((coordsNum - length +1) + "(1) "));
			possibleCoords[1] = coordsArray[0] + "," + (coordsNum - length +1);
			invalidNum[1] = -1;
		}
		else{
			possibleCoords[1] = "X";
			invalidNum[1] = 1;
		}
		//For loop -- determining the # position that the coordLetter would be at to use later and breaks when it find it.
		for (int i = 0; i < letters.length; i++){
			if (coordLet[0] == letters[i]){
				letterPos = i -1;
				break;
			}
		}
		//If else statement -- used to determine if the given start coord can go down (Ex. E5 -> I5)
		//If not then possibleCoords[2] will be set to X and invalidNum[2] is set to 0 to avoid it causing an error
		if (letterPos + length < 10){
			System.out.print(letters[letterPos + length] + (coordsNum + "(2) "));
			possibleCoords[2] = letters[letterPos + length] + "," + (coordsNum);
			invalidNum[2] = -1;
		}
		else{
			possibleCoords[2] = "X";
			invalidNum[2] = 2;
		}
		//If else statement -- used to determine if the given start coord can go right (Ex. E5 -> A5)
		//If not then possibleCoords[3] will be set to X and invalidNum[3] is set to 0 to avoid it causing an error
		if (letterPos - length +2>= 0){
			System.out.print(letters[letterPos - length +2] + ((coordsNum) + "(3) "));
			possibleCoords[3] = letters[letterPos - length +2] + "," + (coordsNum);
			invalidNum[3] = -1;
		}
		else{
			possibleCoords[3] = "X";
			invalidNum[3] = 3;
		}
		System.out.print("\nWhich coords do you want to pick? (enter from the # next to the cords above) ");

		int coordWant = validation(invalidNum, sc.nextInt(), possibleCoords ,sc);
		sc.nextLine();
		//coords = validationPoints(coords, length, validCoords, letters, takenShipCoords, possibleCoords[coordWant], newShipCoords, coordWant, sc);

		//If statement -- making sure that coordWant at 0 is always caught when it is invalid to get user to choose a valid choice.
		if (coordWant == 0 && invalidNum[0] == 0){
			System.out.print("\n\tInvalid Choice. Re-enter your choice (using the numbers above) ");
			coordWant = validation(invalidNum, sc.nextInt(), possibleCoords ,sc);
			sc.nextLine();
		}


		//If else if statement -- seeing what the user chose to get all the coords for the ship.
		if (coordWant == 0){
			for (int i = 0; i < length; i++){
				newShipCoords[i] = coordsArray[0] + "," + (coordsNum + counter -1);
				counter--;
			}
		}
		else if (coordWant == 1){
			for (int i = 0; i < length; i++){
				newShipCoords[i] = coordsArray[0] + "," + (coordsNum - counter +1);
				counter--;
			}
		}
		else if (coordWant == 2){
			for (int i = 0; i < length; i++){
				newShipCoords[i] = letters[letterPos + counter] + "," + (coordsNum);
				counter--;
			}
		}
		else{
			for (int i = 0; i < length; i++){
				newShipCoords[i] = letters[letterPos -counter +2] + "," + (coordsNum);
				counter--;
			}
		}
		String temp;

		newShipCoords = sort(newShipCoords);

		newShipCoords = validationPoints2(newShipCoords, coords, length, validCoords, letters, takenShipCoords, possibleCoords[coordWant], sc);

		return newShipCoords;
	}
	//The method accepts an int, int Array, 1d String array, and Scanner. It will validate that the number given is between 0 and 3
	//As well as make sure it was a valid choice to choose from. Num is then returned.
	public int validation(int[] invalidNums, int num, String[] coords, Scanner sc){
		int counter = -1;
		//While loop -- validating that num is between 0 and 3.
		while (num < 0 || num > 3){
			System.out.print("\n\tEnter a number between 0 and 3 ");
			num = sc.nextInt();
		}
		//If statement  -- validating that the given num is a valid choice. If it is not then the user will be asked to re-enter it.
		//Recusion is then used to make sure that it is re-vavalidated.
		for (int i = 0; i < invalidNums.length; i++){
			counter = i;
			if (coords[num].equals("X") && num != invalidNums[0] && invalidNums[counter] != -1){
				System.out.print("\n\tEnter a valid coordinate choice ");
				num = sc.nextInt();
				num = validation(invalidNums, num, coords, sc);

				return num;
			}
		}

		return num;
	}
	//The method accepts 2 Strings, an int, 1 2d & 2 1d String arrays, a 1d char array, and Scanner
/*	public String validationPoints(String coords, int length, String[][] validCoords, char[] letters, String[] usedCoords, String endCoord, String[] shipCoords , int choice, Scanner sc){
		//For loop -- checking to see if the ending coordinate given equals any of the already used ship coords. If it does
		//the the user enters a new starting position and go to the validpositions method to see what valid positions it can be.
		for (int i = 0; i < usedCoords.length; i++){
			if (endCoord.equalsIgnoreCase(usedCoords[i])){
				System.out.print("\nThe ending coordinates chosen interfere with another ship. \n\tChoose another starting position" +
				"(Letter then number) ");

				coords = validation((sc.nextLine().toUpperCase() + "," + sc.nextLine()), validCoords, usedCoords, sc);

				shipCoords = validPositions(coords, length, validCoords, letters, usedCoords, sc);

				shipCoords = sort(shipCoords);

				if (choice == 0 || choice == 2){
					return shipCoords[0];
				}else{
					return shipCoords[shipCoords.length -1];
				}
			}
		}
		return coords;
	} Method causes program to not work and will still get caught, just not be identified as an endpoint.*/
	public String[] validationPoints2(String[] shipCoords, String coords, int length, String[][] validCoords, char[] letters, String[] usedCoords, String endCoord, Scanner sc){
		//For loops -- validating that shipCoords[j] does not equal any of the usedCoords[i]. If it does then the user enters a new
		//Starting point and sends to various methods to check it.
		for (int i = 0; i < usedCoords.length; i++){
			for (int j = 0; j < shipCoords.length; j++){
				if (shipCoords[j].equalsIgnoreCase(usedCoords[i])){
					System.out.print("\n\tThe coords the ship would go to will interfere with another ship. \n\tEnter a new starting point." +
					"(Letter than Number) ");

					coords = validation((sc.nextLine().toUpperCase() + "," + sc.nextLine()), validCoords, usedCoords, sc);
					shipCoords = validPositions(coords, length, validCoords, letters, usedCoords, sc);

					return shipCoords;
				}
			}
		}
	return shipCoords;
	}
	//The method accepts a 1d String array and sorts it. This sorted array is then returned.
	public String[] sort(String[] newShipCoords){
		String temp;
		//Used to sort the array values so it will always be in the same order.
		for (int j = 0; j < newShipCoords.length; j++) {
			for (int i = j + 1; i < newShipCoords.length; i++) {
				if (newShipCoords[i].compareTo(newShipCoords[j]) < 0) {
					temp = newShipCoords[j];
					newShipCoords[j] = newShipCoords[i];
					newShipCoords[i] = temp;
				}
			}
		}
		String[] sortShipCoords = new String[length];

		//For loop -- copying newShipCoords into sortShipCoords
		for (int i = 0; i < newShipCoords.length; i++)
			sortShipCoords[i] = newShipCoords[i];

		String[] splitShipCoords = sortShipCoords[0].split(",");
		String[] splitShipCoords2 = sortShipCoords[1].split(",");
		String coordNumber = splitShipCoords[1], coordNumber2 = splitShipCoords2[1] ,tempSort;

		//If else if statements -- determining how to sort something when the # of the coord is 10 but only the first one
		if (coordNumber.equals("10") && length == 5 && !(coordNumber2.equals("10"))){
			//for loop -- switching start point with length of the array -1 -i to have sorted in ascending order
			for (int i = 0; i < 5; i++){
				tempSort = newShipCoords[0];
				newShipCoords[0] = newShipCoords[newShipCoords.length -1 -i];
				newShipCoords[newShipCoords.length -1 -i] = tempSort;
			}
		}else if (coordNumber.equals("10") && length == 4 && !(coordNumber2.equals("10"))){
			for (int i = 0; i < 4; i++){
				//for loop -- switching start point with length of the array -1 -i to have sorted in ascending order
				tempSort = newShipCoords[0];
				newShipCoords[0] = newShipCoords[newShipCoords.length -1 -i];
				newShipCoords[newShipCoords.length -1 -i] = tempSort;
			}
		}else if (coordNumber.equals("10") && length == 3 && !(coordNumber2.equals("10"))){
			for (int i = 0; i < 3; i++){
				//for loop -- switching start point with length of the array -1 -i to have sorted in ascending order
				tempSort = newShipCoords[0];
				newShipCoords[0] = newShipCoords[newShipCoords.length-1-i];
				newShipCoords[newShipCoords.length-1-i] = tempSort;
			}
		}else if (coordNumber.equals("10") && length == 2 && !(coordNumber2.equals("10"))){
			for (int i = 0; i < 2; i++){
				//for loop -- switching start point with length of the array -1 -i to have sorted in ascending order
				tempSort = newShipCoords[0];
				newShipCoords[0] = newShipCoords[newShipCoords.length-1-i];
				newShipCoords[newShipCoords.length-1-i] = tempSort;
			}
		}
		return newShipCoords;
	}
}