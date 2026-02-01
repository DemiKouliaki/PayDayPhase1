package model;

public class MessagePosition extends Board
{
	private boolean CardDraw;
	/**
	 * Constructor: create a  new Message position on board
	 * @param image: image path of the message position
	 * @param NumberOfPositionOnTheBoard
	 * @param CardDraw: if on the card is the number 1, draw 1 card else 2
	 */
	MessagePosition(String image, int NumberOfPositionOnTheBoard, boolean CardDraw) 
	{
		super(image, NumberOfPositionOnTheBoard);
		this.CardDraw=CardDraw;
	}
	/**
	 * Accessor
	 * @return if on the card is the number 1, draw 1 card else 2
	 */
	public boolean getCardDraw()
	{
		return CardDraw;
	}
	/**
	 * postcondition: draw 1 or 2 message cards
	 */
	public void ActionOfTheMessagePosition()
	{
		
	}
}
