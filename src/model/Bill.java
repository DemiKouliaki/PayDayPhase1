package model;

public class Bill extends MessageCard 
{
	/**
	 * constructor: create a new Bill Card 
	 * @param image the card's image
	 * @param message the card's message
	 * @param money the money that the card cost 
	 * @param buttontext the text inside the button
	 * precondition: image have the correct path, money is positive
	 * postcondition: creates a card with image, message, money and buttontext
	 */
	
	Bill(String image, String message, int money, String buttontext) 
	{
		super(image, message, money, buttontext);
	}

	/**
	 * postcondition: keep card and pay the bill at the end of the month
	 */
	public void ActionOfTheCard()
	{
		
	}
}
