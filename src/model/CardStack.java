package model;

import java.util.ArrayList;

public class CardStack extends Card
{
	/**
	 * Constructor: create a new card stack
	 * @param image: the image path of the card stack
	 * @param message: the message of the card
	 */
	CardStack(String image, String message) 
	{
		super(image, message);
	}

	ArrayList<MessageCard> messagecardstack;
	ArrayList<DealCard> dealcardstack;
	/**
	 * postcondition suffle the card stack
	 */
	public void ShuffleCardStack()
	{
	}
	/**
	 * @return the card that the player draw
	 */
	public Card DrawCard()
	{
		return null;	
	}
	/**
	 * @return true if it is empty
	 */
	public boolean isEmpty()
	{
		return false;
	}
	/**
	 * postcondition: if the palyer don't want it return it to stack
	 */
	public void IfRejectedAddBackToStack()
	{
		
	}
}
