package model;

public class MoveToDealBuyer extends MessageCard
{
	/**
	 * Constructor:create a new MoveToDealBuyer message card
	 * @param image: image path of the MoveToDealBuyer card 
	 * @param message: message of the card
	 * @param money:money that the cost
	 * @param buttontext: the text of the button
	 * precondition: image path correct, money positive
	 */
	MoveToDealBuyer(String image, String message, int money, String buttontext) 
	{
		super(image, message, money, buttontext);
	}

	/**
	 * postcondition: the player go to the nearest buyer position
	 */
	public void ActionOfTheCard()
	{
		
	}
}
