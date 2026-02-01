package model;

public class Advertisement extends MessageCard
{

	/**
	 * construstor:create a new advertisement card
	 @param image the card's image
	 * @param message the card's message
	 * @param money the money that the card cost 
	 * @param buttontext the text inside the button
	 * precondition: image have the correct path, money is positive
	 * postcondition:  creates a card with image, message, money and buttontext
	 */
	Advertisement(String image, String message, int money, String buttontext) 
	{
		super(image, message, money, buttontext);
	}

	/**
	 * postcondition: sell the advertisement if the player wants 
	 */
	public void ActionOfTheCard()
	{
		
	}
}
