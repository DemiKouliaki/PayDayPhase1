package model;

public class TakeTheNeigborMoney extends MessageCard
{
	/**
	 * Constructor:create a new take the neighbor money card
	 * @param image the card's image
	 * @param message the card's message
	 * @param money the money that the card cost 
	 * @param buttontext the text inside the button
	 * precondition: image have the correct path, money is positive
	 * postcondition: creates a card with image, message, money and buttontext
	 */
	TakeTheNeigborMoney(String image, String message, int money, String buttontext) 
	{
		super(image, message, money, buttontext);
	}
	/**
	 * postcondition: take money from the neighbor
	 */
	public void ActionOfTheCard()
	{
		
	}
	
}
