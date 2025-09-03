package sprites;

import processing.core.PImage;


/** 
 * 
 * contains information and visuals for decorations which are displayed in the shop
 * @author Ranya
 * @version 5/4/25
 */
public class Decorations extends Sprite {
	/** 
	 * 
	 * width of decoration image
	 */
	public static final int DEC_WIDTH = 200;
	
	/** 
	 * 
	 * height of decoration image
	 */
	public static final int DEC_HEIGHT = 200;
	
	private boolean isBought;
	private int price;
	private String name;
	
	/**
	 * Creates a decoration with an image, price, name, position at (x,y), and width and height of 200
	 * @param img the image of the decoration
	 * @param x the x-coordinate of the decoration's position
	 * @param y the y-coordinate of the decoration's position
	 * @param price the price of the item
	 * @param name the name of the item
	 */
	public Decorations (PImage img, int x, int y, int price, String name) {
		super(img, x, y, DEC_WIDTH, DEC_HEIGHT);
		isBought = false;
		this.price = price;
		this.name = name;
	}
	
	/**
	 * Gets the name field
	 * @return the name of the decoration
	 */
	public String getName() {
		return name;
	}
	
	/**
	 * Gets the price field
	 * @return the price of the decoration
	 */
	public int getPrice() {
		return price;
	}
	
	/** 
	 * 
	 * Updates status of the decoration to bought and adds it to player's aquarium
	 */
	public void buy() {
		isBought = true;
	}

	
}
