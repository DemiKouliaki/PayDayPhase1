package model;

public class ThursdayRise 
{
	private String image, message, buttontext1,buttontext2;
	private int price=300;
	/**
	 * Constructor:create a new ThursdayRise
	 */
	ThursdayRise()
	{
	 
	}
	/**
	 * Accessor
	 * @return image
	 */
	public String getImage()
	{
		return image;
	}
	/**
	 * Accessor
	 * @return message
	 */
	public String getMessage()
	{
		return message;
	}
	/**
	 * Accessor
	 * @return buttonmessage1: text of the first button
	 */
	public String getButtonMessage1()
	{
		return buttontext1;
	}
	/**
	 * Accessor
	 * @return buttonmessage2: text of the second button
	 */
	public String getButtonMessage2()
	{
		return buttontext2;
	}
	public void choice()
	{
		
	}
	/**
	 * @return price
	 * postcondition:if the player have the right choice he wins the money or lose
	 */
	public int result()
	{
		return price;
	}
}
