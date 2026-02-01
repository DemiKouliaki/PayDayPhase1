package view;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import controller.Controller;
import model.Player;
import model.MessageCard;
import model.Board;
import model.DealCard;
public class Gui 
{
	private Controller game;
	private JFrame frame;
	private JPanel board, boardimage, rightpanel, player1,player2,infobox,messagecard,dealcard;
	private JPanel position;               //=new JPanel(new GridLayout(5,7))
	private JPanel[] steps=new JPanel[32];
	private JButton DealCard,MessageCard,Dice1,Dice2,MyDealCards1,MyDealCards2,GetLoan1,GetLoan2,EndTurn1,EndTurn2;
	private JLabel PayDayImage,DiceImage1,DiceImage2,Jackpot;
	private JTextField money1,money2,loan1,loan2,bills1,bills2,info1,info2,info3,info4,infoOfJackpot;
	private JTextField[] daysofmonth;
	private ImageIcon image;
	
	/**
	 * Constructor: create a new gui
	 */
	Gui()
	{
		
	}
	/**
	 * postcondition:the game starts
	 */
	public void startgame()
	{
		
	}
	/**
	 * postcondition:initialize the game gui
	 */
	public void newgame()
	{
		
	}
	/**
	 * Transformer
	 * postcondition: set the info box
	 */
	public void setInfoBox()
	{
		
	}
	/**
	 * Transformer
	 * postcondition: set the board
	 */
	public void setBoardPositions()
	{
		
	}
	/**
	 * Transformer
	 * postcondition: set player's panel
	 */
	public void setPlayersPanel()
	{
		
	}
	/**
	 * Transformer
	 * postcondition: set the jackpot info
	 */
	public void setJackpotInfo()
	{
		
	}
	/**
	 * @param player
	 * @param messagecard
	 * postcondition: if the player push the button messagecard take a card
	 */
	public void MessageCard(Player player,MessageCard messagecard)
	{
		
	}
	/**
	 * @param player
	 * @param dealcard
	 * postcondition: if the player push the button dealcard take a card
	 */
	public void DealCard(Player player, DealCard dealcard)
	{
		
	}
	/**
	 * @param player
	 * postcondition: if the player is on the sunday position do the match
	 */
	public void Sunday(Player player)
	{
		
	}
	/**
	 * @param player
	 * postcondition: if the player is on the thursday position do the rise
	 */
	public void Thursday(Player player)
	{
		
	}
	/**
	 * postcondition: move the player in a other position
	 */
	public void move()
	{
		
	}
	/**
	 * @param player
	 * @param position
	 * postcondition: do the action of the position
	 */
	public void ActionOfThePosition(Player player,Board position)
	{
		
	}
	/**
	 * postcondition: if the player push the mydealcards button show the deal card's 
	 */
	public void showMyDealCards()
	{
		
	}
	/**
	 * postcondition: if the player push the rolldice button roll the dice
	 */
	public void changeTheDice()
	{
		
	}
}
