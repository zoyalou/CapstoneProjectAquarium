package sprites;

import java.awt.Rectangle;
import java.util.ArrayList;
/** 
 * 
 * contains information and visuals for fish which are displayed in the inventory
 * @author Rishika
 * @version 5/4/25
 */
import java.util.List;
import sprites.Net;
import processing.core.PApplet;
import processing.core.PImage;
import screens.InventoryScreen;
import screens.FishingScreen;

public class Fish extends Sprite {
	private int width, height;
	private boolean isCaught;
	private String species;
	private double velocity;
	private boolean swimDir; //true = to the left, false = to the right


	/** 
	 * @author Rishika
     * @version 5-4-2025
	 * initializes fish image, position, and random species/size
	 */
	public Fish(PImage img, int x, int y, int w, int h, String species) {
		super(img, x, y, w, h);
		isCaught = false;
		this.width = w;
		this.height = h;
		this.velocity = 2+Math.random() * 2;
		this.species = species;
       
		swimDir = true;
        
        
	}

	// METHODS
	
	/** 
	 * 
	 * changes status to caught and adds fish to player's aquarium,
	 * also updating the fish count for its species
	 */
	public void fishCaught(Fish fish) {
		isCaught = true;
	}
	
	/**
	 * @return the catch status of this fish
	 */
	public boolean isCaught() {
		return isCaught;
	}
	

	/**
	 * Sets velocity of this fish
	 * @param vel the velocity to set the fish to
	 */
	public void setVelocity(double vel) {
		velocity = vel;
	}
	
	/**
	 * moves the fish across the screen to the left
	 */
	public void swim() {
		setX(getX()-velocity);
		swimDir = true;
	}
	
	/**
	 * moves the fish across the screen to the right
	 */
	public void swimBack() {
		setX(getX()+velocity);
		swimDir = false;
	}
	
	/**
	 * Flips the image of the fish and changes its swim direction to the opposite of previous direction
	 */
	public void toggleSwimDir() {
		this.toggleFlip(); //flip image
		swimDir = !swimDir;
	}
	
	/**
	 * Gets the direction of fish swimming
	 * @return true if the fish is swimming to the left
	 */
	public boolean getSwimDir() {
		return swimDir;
	}
	
	/**
	 * Gets the species of the fish
	 * @return the name of the fish species
	 */
	public String getSpecies() {
		return species;
	}
	
	/**
	 * Gets the size of the fish
	 * @return the size of the fish
	 */
	public int getSize() {
		return width;
	}
	


}
