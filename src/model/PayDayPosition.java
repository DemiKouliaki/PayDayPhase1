package model;

public class PayDayPosition extends Board
{
	/**
	 * Constructor: create a new payday position on board
	 * @param image: image path for the position
	 * @param NumberOfPositionOnTheBoard
	 * precondition: image path correct
	 */
	PayDayPosition(String image, int NumberOfPositionOnTheBoard) 
	{
		super(image, NumberOfPositionOnTheBoard);
	}
	/**
	 * postcondition: the player gets 3500 money,pay bills, pay taxes, pay loan and makes some action if the game ends ot not
	 */
	public void ActionOfPayDayPosition()
	{
		                                         //pay the bills, loan , loan taxes ect.
	}
}
