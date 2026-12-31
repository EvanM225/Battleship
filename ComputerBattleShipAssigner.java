// 5/30/2023
// Class program for BattleShipDriver It used a randomly generated start value to choose an endpoint. If it works then it will choose
//that endpoint to get all the coords of a ship and returns it to the driver to be used.

import java.util.*;

public class ComputerBattleShipAssigner{

	//Declaring Instance Variables
	private int length;
	private char[] letters;

	//Constructore
	public ComputerBattleShipAssigner(int l, char[] let){
		length = l;
		letters = let;
	}
	//The method accepts a 1d and 2d string array. Using a rng it will get a random starting coordinate.
	//this is then sent to setShip to get the complete coordList. coordList is then returned.
	public String[] assignValues(String[] compCompletedShipCoords, String[][] validCoords){
		Random rn = new Random();
		int rand1, rand2;

		rand1 = rn.nextInt(10);
		rand2 = rn.nextInt(10) +1;

		String coord = validation((letters[rand1] + "," + rand2), compCompletedShipCoords);

		String[] coordList = setShip(coord, compCompletedShipCoords, validCoords);

		return coordList;
	}
	//The method accepts a 1d/2d String array and returns a coord. It will see if a coordinate matched any of the previous ship coords.
	public String validation(String coord, String[] compCompletedShipCoords){
		Random rn = new Random();

		//for loop -- checking to see if coord equals any of the previous ship coords. If it does then
		//It will randomly generate a new coord and use recusion to revalidate.
		for (int i = 0; i < compCompletedShipCoords.length; i++){
			if (coord.equalsIgnoreCase(compCompletedShipCoords[i])){
				int rand1 = rn.nextInt(10);
				int rand2 = rn.nextInt(10) +1;

				coord = validation((letters[rand1] + "," + rand2), compCompletedShipCoords);
			}
		}
		return coord;
	}
	//The method accepts a String, and a 1d and 2s String arrays. It will find all possible endpoints from the starting coord.
	//Then randomly generates the endPoint to choose from and validates that it does not intersect any other ship.
	//When the end point is valid it will return the coordinates for the ship. CoordList is then returned.
	public String[] setShip(String coord, String[] compCompletedShipCoords, String[][] validCoords){
		//Declaring Variables
		Random rn = new Random();
		String[] coordList = new String[length], possibleCoords = new String[4];
		String[] coordsArray = coord.split(","), newShipCoords = new String[length];
		int coordsNum = Integer.parseInt(coordsArray[1]);
		char[] coordLet = coordsArray[0].toCharArray();
		int letterPos = 0;
		boolean isValid1 = false, isValid2 = false, isValid3 = false, isValid4 = false;

		//If statement -- seeing if from the start coord can go right (Ex. E5 -> E9)
		if (coordsNum + length <= 10){
			possibleCoords[0] = coordsArray[0] + "," + (coordsNum + length -1);
			isValid1 = true;
		}

		//If statement -- seeing if from the start coord can go left (Ex. E5 -> E1)
		if (coordsNum - length +1 > 0){
			possibleCoords[1] = coordsArray[0] + "," + (coordsNum - length +1);
			isValid2 = true;
		}

		//For loop seeing what position the coordLetter is at to use later & breaks when matches.
		for (int i = 0; i < letters.length; i++){
			if (coordLet[0] == letters[i]){
				letterPos = i -1;
				break;
			}
		}

		//If statement -- seeing if from start coord can go down (Ex. E5 -> I5)
		if (letterPos + length < 10){
			possibleCoords[2] = letters[letterPos + length] + "," + (coordsNum);
			isValid3 = true;
		}

		//If statement -- seeing if from start coord can go up (Ex E5 - A5)
		if (letterPos - length +2>= 0){
			possibleCoords[3] = letters[letterPos - length +2] + "," + (coordsNum);
			isValid4 = true;
		}

		int counter = length;
		int choice = rn.nextInt(4);

		//If else if statements. whenever a choice is valid and is chosen then will use that to get all the coords of the ship.
		//Otherwise it will re-validate the coords to choose again.
		if (isValid1 == true && choice == 1){
			for (int i = 0; i < length; i++){
				coordList[i] = coordsArray[0] + "," + (coordsNum + counter -1);
				counter--;
			}
		}
		else if (isValid2 == true && choice == 2){
			for (int i = 0; i < length; i++){
				coordList[i] = coordsArray[0] + "," + (coordsNum - counter +1);
				counter--;
			}
		}
		else if (isValid3 == true && choice == 3){
			for (int i = 0; i < length; i++){
				coordList[i] = letters[letterPos + counter] + "," + (coordsNum);
				counter--;
			}
		}
		else if (isValid4 == true && choice == 4){
			for (int i = 0; i < length; i++){
				coordList[i] = letters[letterPos -counter +2] + "," + (coordsNum);
				counter--;
			}
		}
		else{
			int rand1 = rn.nextInt(10);
			int rand2 = rn.nextInt(10) +1;

		    coord = validation((letters[rand1] + "," + rand2), compCompletedShipCoords);
		    coordList = setShip(coord, compCompletedShipCoords, validCoords);
		}

		coordList = validPositions(coordList, compCompletedShipCoords, coord, validCoords);

		return coordList;
	}
	//The method accepts a String, 2 1d String arrays, and a 2d String array. It will see if any position of the ship coords
	//Matched any of the previously used coords. If it does then it will get a new starting position and re-determine the ship coords.
	//the Coordlist is then returned.
	public String[] validPositions(String[] coordList, String[] compCompletedShipCoords, String coords, String[][] validCoords){
		Random rn = new Random();

		//for loops -- used to see if any of the coordlist values matched any of the already used ship coords.
		//If it does then a new start position is gotten to re choose the ending coord to get the new coordList.
		for (int i = 0; i < compCompletedShipCoords.length; i++){
			for (int j = 0; j < coordList.length; j++){
				if (coordList[j].equalsIgnoreCase(compCompletedShipCoords[i])){
					int rand1 = rn.nextInt(10);
					int rand2 = rn.nextInt(10) +1;

					coords = validation((letters[rand1] + "," + rand2), compCompletedShipCoords);
					coordList = setShip(coords, compCompletedShipCoords, validCoords);
					return coordList;
				}
			}
		}
		return coordList;
	}
}