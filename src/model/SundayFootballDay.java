package model;

public class SundayFootballDay 
{
	private String image,message, buttonmessage1, buttonmessage2, buttonmessage3,buttonmessage4;
	private int price=500;
	/**
	 * Constructor:create a new SundayFootballDay
	 */
	SundayFootballDay()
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
		return buttonmessage1;
	}
	/**
	 * Accessor
	 * @return buttonmessage2:text of the second button
	 */
	public String getButtonMessage2()
	{
		return buttonmessage2;
	}
	/**
	 * Accessor
	 * @return buttonmessage3:text of the third button
	 */
	public String getButtonMessage3()
	{
		return buttonmessage3;
	}
	/**
	 * Accessor
	 * @return buttonmessage4:text of the forth button
	 */
	public String getButtonMessage4()
	{
		return buttonmessage4;
	}
	void choice()
	{
		
	}
	/**
	 * Accessor
	 * @return price
	 * postcondition:if the player have the right choice he wins the money or lose
	 */
	public int result()
	{
		return price;        //havent fix the code yet
	}
}
