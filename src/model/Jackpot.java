package model;

public class Jackpot 
{
	private int moneyOfTheJackpot=0;
	/**
	 * Constructor: create a new Jackpot  
	 */
	Jackpot()
	{
		
	}
	/**
	 * Accessor
	 * @return the money of the jackpot
	 */
	public int getMoneyOfTheJackpot()
	{
		return moneyOfTheJackpot;
	}
	/**
	 * Transformer 
	 * @param moneyOfTheJackpot
	 */
	public void setMoneyOfTheJackpot(int moneyOfTheJackpot)
	{
		this.moneyOfTheJackpot=moneyOfTheJackpot+this.moneyOfTheJackpot;
	}
	
	public void AddMoneyOnTheJackpot(int money)      //if we have charity ect.
	{
		
	}
	/**
	 * Accessor: if the player win the jackpot
	 * @return the money of the jackpot
	 */
	public int winTheJackpot()
	{
		return moneyOfTheJackpot;
	}
}
