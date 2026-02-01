package model;

import java.util.ArrayList;

public class Player 
{
	private int money=0, loan=0, bills=0, numberofmonths,position=0;
	private ArrayList<DealCard> myDealCards=new ArrayList<>();
	private String playersname;
	private boolean turn;
	private Dice dice;
	/**
	 * Constructor: create a new Player
	 * @param name: the name of the player
	 */
	Player(String name)
	{
		myDealCards=new ArrayList<>();
		dice=new Dice(bills, turn);
	}
	
	/**
	 * Accessor
	 * @return true if it's empty
	 */
	public boolean EmptyCards()
	{
		return myDealCards.isEmpty();
	}
	/**
	 * Accessor
	 * @return the money that the player has
	 */
	public int getMoney()
	{
		return money;
	}
	/**
	 * Accessor
	 * @return the loan that the player has
	 */
	public int getLoan()
	{
		return loan;
	}
	/**
	 * Accessor
	 * @return the bill that the player has
	 */
	public int getBills()
	{
		return bills;
	}
	/**
	 * Accessor
	 * @return the position of the player on the board
	 */
	public int getPosition()
	{
		return position;
	}
	/**
	 * Accessor
	 * @return the months that the player will play
	 */
	public int getNumberofmonths()
	{
		return numberofmonths;
	}
	/**
	 * Accessor
	 * @return the name of the player
	 */
	public String getName()
	{
		return playersname;
	}
	/**
	 * Accessor
	 * @return true if the player have to play
	 */
	public boolean getTurn()
	{
		return turn;
	}
	/**
	 * Accessor
	 * @return dice
	 */
	public Dice getDice()
	{
		return dice;
	}
	/**
	 * Transformer
	 * @param money
	 * postcondition:changes the player's money
	 */
	public void setMoney(int money)
	{
		this.money=money+this.money;
	}
	/**
	 * Transformer
	 * @param loan
	 * postcondition:changes the player's loan
	 */
	public void setLoan(int loan)
	{
		this.loan=loan+this.loan;
	}
	/**
	 * Transformer
	 * @param bills
	 * postcondition:changes the player's bill
	 */
	public void setBills(int bills)
	{
		this.bills=bills+this.bills;
	}
	/**
	 * Transformer
	 * @param numberofmonths
	 *postcondition:set the number of the months that the player will play
	 */
	public void setNumberofMonths(int numberofmonths)
	{
		this.numberofmonths=numberofmonths;
	}
	/**
	 * Transformer
	 * @param turn
	 * postcondition: put true or false depending if the player has played or not
	 */
	public void setTurn(boolean turn)
	{
		this.turn=turn;
	}
	/**
	 * postcondition: if the player want to buy the card put it in the array list 
	 * @param C
	 */
	public void BuyDealCard(DealCard C)
	{
		
	}
	/**
	 * postcondition:sell a card, delete from the array list
	 */
	public void SellDealCard()
	{
		
	}
	
}