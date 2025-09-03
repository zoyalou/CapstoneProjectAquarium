package sprites;

import processing.core.PImage;

/** 
 * 
 * contains information about the player (fisherman) appearance
 * @author Zoya
 * @version 5/4/25
 */
public class Player extends Sprite {
	//FIELDS
	
	public static final int PLAYER_WIDTH = 150;
	public static final int PLAYER_HEIGHT = 150;
	private double velocity;
	
	/** 
	 * 
	 * initializes player position and horizontal velocity
	 */
	public Player(PImage img, int x, int y) {
		super(img, x, y, PLAYER_WIDTH, PLAYER_HEIGHT);
		velocity = 0;
	}
	
	//METHODS
	
	/**
	 * Makes player move left or right across the window
	 * @param dir -1 for left, 1 for right
	 * 
	 */
	public void move(int dir) {
		if (dir == -1) {
			x = x - 5;
		}
		if (dir == 1) {
			x = x + 5;
		}
	}
		
	
}
