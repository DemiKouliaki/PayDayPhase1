package model;

public class Sweepstakes extends Board
{
	/**
	 * Constructor:create a new sweepstakes position on the board
	 * @param image:image path of the position
	 * @param NumberOfPositionOnTheBoard
	 * precondition:image path correct
	 */
	Sweepstakes(String image, int NumberOfPositionOnTheBoard) 
	{
		super(image, NumberOfPositionOnTheBoard);
	}
	/**
	 * postcondition: throw again the dice and win money
	 */
	public void ActionOfTheSweepstakes()
	{
		
	}
}
