package model;

public class Deal extends Board
{
	/**
	 * Constructor: create a new deal board position
	 * @param image: the image of the deal board position
	 * @param NumberOfPositionOnTheBoard: the number of the position that the deal board position is on
	 * precondition: image path is correct, number of position is positive and between 1-31
	 */
	Deal(String image, int NumberOfPositionOnTheBoard)
	{
		super(image, NumberOfPositionOnTheBoard);
	}
	/**
	 * postcondition: take a deal card
	 */
	public void ActionOfTheDealPosition()
	{
		
	}
}
