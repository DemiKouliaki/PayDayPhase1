package model;

public class DealCard extends Card 
{
	private int moneytobuyit,moneytosellit;
	private String firstbuttontext,secondbuttontext;
	/**
	 * Constructor: create a new Deal card 
	 * @param image: the image path
	 * @param message: the message of the card
	 * @param moneytosellit: the money that the player will get if they don't want the card 
	 * @param moneytobuyit:the money that the player must give if they want the card
	 * @param firstbuttontext: the first button's text
	 * @param secondbuttontext: the second button text
	 * precondition: image path correct, moneytosellit and moneytobuy it must be positive
	 * postcondition:create that deal card
	 */
	DealCard(String image, String message,int moneytosellit, int moneytobuyit,String firstbuttontext, String secondbuttontext) 
	{
		super(image, message);
		this.moneytobuyit=moneytobuyit;
		this.moneytosellit=moneytosellit;
	}
	/**
	 * Accessor
	 * @return the sell value of the card
	 */
	public int getmoneytosellit() 
	{
		return moneytosellit;
	}
	/**
	 * Accessor
	 * @return the buy value of the card
	 */
	public int getmoneytobuyit() 
	{
		return moneytobuyit;
	}
	/**
	 * Accessor
	 * @return the first's button text
	 */
	public String getfirstbuttontext()
	{
		return firstbuttontext;
	}
	/**
	 * Accessor
	 * @return the second's button text
	 */
	public String getsecondbuttontext()
	{
		return secondbuttontext;
	}
	/**
	 * postcondition: buy the card if the player wants
	 */
	void ActionoftheCard()
	{
		
	}
}
