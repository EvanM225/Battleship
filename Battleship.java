// 5/30/2023

import java.util.*;

public class Battleship{

	//Instance variables
	private int attCoordCount = 0;
	private String[] attCoord = new String[100], airCraft = new String[5];
	private String[] battleShip = new String[4], destroyer = new String[3], submarine = new String[3], patrolBoat = new String[2];

	public Battleship(String[] ac, String[] b, String[] d, String[] s, String[] pb)
	{
		for (int i = 0; i < airCraft.length; i++)
			airCraft[i] = ac[i];

		for (int i = 0; i < battleShip.length; i++)
			battleShip[i] = b[i];

		for (int i = 0; i < destroyer.length; i++)
		{
			destroyer[i] = d[i];
			submarine[i] = s[i];
		}

		for (int i = 0; i < patrolBoat.length; i++)
			patrolBoat[i] = pb[i];
	}

	//Mutator methods - changes coordinates of the boats
	public void setAir(String[] coords)
	{
		for (int i = 0; i < airCraft.length; i++)
			airCraft[i] = coords[i];
	}
	public void setBat(String[] coords)
	{
		for (int i = 0; i < battleShip.length; i++)
			battleShip[i] = coords[i];
	}
	public void setDes(String[] coords)
	{
		for (int i = 0; i < destroyer.length; i++)
			destroyer[i] = coords[i];
	}
	public void setSub(String[] coords)
	{
		for (int i = 0; i < submarine.length; i++)
			submarine[i] = coords[i];
	}
	public void setPat(String[] coords)
	{
		for (int i = 0; i < patrolBoat.length; i++)
			patrolBoat[i] = coords[i];
	}

	//Accessor methods
	public String[] getAir()
	{	return airCraft;	}

	public String[] getBat()
	{	return battleShip;	}

	public String[] getDes()
	{	return destroyer;	}

	public String[] getSub()
	{	return submarine;	}

	public String[] getPat()
	{	return patrolBoat;	}

	//Accepts a string and returns a string
	//Determine if the coordinates provided has already been used in an attack
	public static String validateAtt(String coord, int attCoordCount, String[] attCoord, Scanner sc)
	{
		for (int i = 0; i < attCoordCount; i++)
		{
			while (coord.equalsIgnoreCase(attCoord[i]) && !(attCoord[i].equals(null)))
			{
				System.out.print("\n\tERROR: Please enter a coordinate that has not been attacked (Ex. A 1): ");
				String letter = sc.nextLine();
				String number = sc.nextLine();

				coord = letter + "," + number;

				coord = validateAtt(coord, attCoordCount, attCoord, sc);
				break;
			}
		}
		return coord;
	}


}