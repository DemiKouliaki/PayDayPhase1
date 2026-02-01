package model;

public class Charity extends MessageCard
{
	/**
	 * Constructor: create a new charity card
	 * @param image the card's image
	 * @param message the card's message
	 * @param money the money that the card cost 
	 * @param buttontext the text inside the button
	 * precondition: image have the correct path, money is positive
	 * postcondition: creates a card with image, message, money and buttontext
	 */
	Charity(String image, String message, int money, String buttontext) 
	{
		super(image, message, money, buttontext);
	}
	
	/**
	 * postcondition:give the money to the jackpot
	 */
	public void ActionOfTheCard()
	{
		
	}
}
