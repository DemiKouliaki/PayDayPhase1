package model;

public abstract class Card 
{
	private String image,message;
	/**
	 * Constructor: create a new card
	 * @param image: the image path of the card
	 * @param message: the message of the card
	 */
	Card(String image,String message)
	{
		this.image=image;
		this.message=message;
	}
	/**
	 * Accesor
	 * @return the image path
	 */
	public String getImage()
	{
		return image;
	}
	/**
	 * Accesor
	 * @return the message of the card
	 */
	public String getmessage()
	{
		return message;
	}
}
