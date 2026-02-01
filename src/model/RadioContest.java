package model;

public class RadioContest extends Board
{
	private int price=1000;
	/**
	 * Constructor:create a new radio contest position on board
	 * @param image:image path of the position
	 * @param NumberOfPositionOnTheBoard
	 * precondition:image path correct
	 */
	RadioContest(String image, int NumberOfPositionOnTheBoard) 
	{
		super(image, NumberOfPositionOnTheBoard);
	}
	/**
	 * postcondition:if the player wins he takes 1000 money
	 */
	public void ActionOfTheRadioContestPosition()
	{
		
	}
	/**
	 * Accessor
	 * @return price for the winner
	 */
	public int getPrice() 
	{
		return price;
	}
}
