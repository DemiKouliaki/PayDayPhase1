package model;

public class Lottery extends Board
{
	/**
	 * Constructor: create a new Lottery board position
	 * @param image: the image path for the lottery board position
	 * @param NumberOfPositionOnTheBoard 
	 * precondition: image path correct, number position between 1-31
	 */
	Lottery(String image, int NumberOfPositionOnTheBoard) 
	{
		super(image, NumberOfPositionOnTheBoard);
	}
	/**
	 * postcondition: a player win 1000 
	 */
	public void ActionOfTheLotteryPosition()
	{
		
	}
}
