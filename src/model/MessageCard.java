package model;

public abstract class MessageCard extends Card
{
	private int money;
	private String buttontext;
	/**
	 * Constructor: create new MessageCard 
	 * @param image: image path of the message card
	 * @param message:the message of the card
	 * @param money: the money the player must give for a specific card
	 * @param buttontext: the text on the button
	 */
	MessageCard(String image, String message, int money, String buttontext) 
	{
		super(image, message);
		this.money=money;
		this.buttontext=buttontext;
	}
	/**
	 * Accessor
	 * @return the money that the player must give for a specific card
	 */
	public int getmoney()
	{
		return money;
	}
	/**
	 * Accessor
	 * @return the button text
	 */
	public String getbuttontext()
	{
		return buttontext;
	}
	/*
	 * every class that extends this class must have it
	 */
	public abstract void ActionOfTheCard();
}