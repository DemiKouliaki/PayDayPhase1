package model;

public abstract class Board 
{
	
	private String image, name;
	public int NumberOfPositionOnTheBoard;
	/**
	 * Constructor: create a new board position
	 * @param image: the image of the board position
	 * @param NumberOfPositionOnTheBoard: number of the position on the board 
	 */
	Board(String image, int NumberOfPositionOnTheBoard)
	{
		this.image=image;
		this.NumberOfPositionOnTheBoard=NumberOfPositionOnTheBoard;
	}
	/**
	 * Accessor 
	 * @return the image (image path)
	 */
	public String getImage()
	{
		return image;
	}
	/*
	 * Accesor 
	 * @return the name of the position
	 */
	public String getName()
	{
		return name;
	}
	/**
	 * Accessor
	 * @return the number of the position that the player is on
	 */
	public int getNumberOfPositionOnTheBoard()
	{
		return NumberOfPositionOnTheBoard;
	}
	/**
	 * Transformer
	 * @param name 
	 */
	public void setName(String name)
	{
		this.name=name;
	}
	/**
	 * Accessor
	 * @return true if it is Sunday and false if it isn't Sunday
	 */
	public boolean ItIsSunday()
	{
		return false;                        //i havent done the code yet
	}
	/**
	  * Accessor
	 * @return true if it is Thursday and false if it isn't Thursday
	 */
	public boolean ItIsThurday()
	{
		return false;						 //i havent done the code yet
	}
	
}
