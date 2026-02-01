package controller;

import model.Board;
import model.CardStack;
import model.Jackpot;
import model.Player;
import view.Gui;

public class Controller 
{
	private Player player1,player2;
	private Board board;
	private CardStack cardstack;
	private Jackpot myjackpot;
	private boolean startTheGame;
	private Gui myGui;
	/**
	 * Constructor: create a new controller
	 */
	Controller()
	{
		
	}
	/**
	 * postcondition: initialize the game's info
	 */
	public void initializeTheGame()
	{
		
	}
	/**
	 * postcondition:fixes the board with random position
	 */
	private static void fixRandomPositions()
	{
		
	}
	/**
	 *  postcondition:initialize the cards
	 */
	public void initializeTheCards()
	{
		
	}
	/**
	 * Transformer: set how many months wants the player want to play
	 * @param months
	 */
	public void setMonths(int months)
	{
		
	}
	/**
	 * Accessor
	 * @return true if the game ended
	 */
	public boolean theGameEnded()
	{
		return false;
	}
	/**
	 * Accessor
	 * @return the player that won
	 */
	public Player winner()
	{
		return player1;
	}
}
