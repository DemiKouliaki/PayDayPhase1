package model;

public class Buyer extends Board
{
	/**
	 * Constructor: create a new buyer board position
	 * @param image: the image of the buyer board position
	 * @param NumberOfPositionOnTheBoard: the number of the position that the buyer board position is on
	 * precondition: image path is correct, number of position is positive and between 1-31
	 */
	Buyer(String image, int NumberOfPositionOnTheBoard) 
	{
		super(image, NumberOfPositionOnTheBoard);
	}
	/**
	 * postcondition: sell a deal card 
	 */
	public void ActionOfTheBuyerPosition()
	{
		
	}
}
