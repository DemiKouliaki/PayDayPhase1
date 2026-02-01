package model;

public class PayTheNeighbor extends MessageCard
{
	/**
	 * Constructor: create a new paytheneighbor position on board
	 * @param image:image path of the position
	 * @param message:message of the position
	 * @param money:money that the player must pay
	 * @param buttontext: text of the button
	 * precondition: image path correct, money positive
	 */
	PayTheNeighbor(String image, String message, int money, String buttontext) 
	{
		super(image, message, money, buttontext);
	}
	/**
	 * postcondition: the player pays the neighbor 
	 */
	public void ActionOfTheCard()
	{
		
	}
}
