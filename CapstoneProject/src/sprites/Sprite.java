package sprites;

import java.awt.geom.Rectangle2D;
import processing.core.PApplet;
import processing.core.PImage;


/** 
 * 
 * class for other sprites to extend from
 * @author Ranya
 * @version 5/4/25
 */
public class Sprite extends Rectangle2D.Double {
	
	// FIELDS
	protected PImage image;
	private boolean isFlipped;
	
	// CONSTRUCTORS
	
	/** 
	 * 
	 * initializes a sprite without visual display
	 */
	public Sprite(int x, int y, int w, int h) {
		this(null, x, y, w, h);
		isFlipped = false;
	}
	
	/** 
	 * 
	 * initializes a sprite with visual display
	 */
	public Sprite(PImage img, int x, int y, int w, int h) {
		super(x,y,w,h);
		image = img;
		isFlipped = false;
	}
	
	
	// METHODS	
	/** 
	 * 
	 * moves the sprite to a new location
	 * @param x the x-coord of the new location
	 * @param y the y-coord of the new location
	 */
	public void moveToLocation(double x, double y) {
		super.x = x;
		super.y = y;
	}
	
	public PImage getImage() {
		return image;
	}
	
	/** 
	 * 
	 * moves the sprite by a specified amount
	 * @param x the amount to move in the x-direction
	 * @param y the amount to move in the y-direction
	 */
	public void moveByAmount(double x, double y) {
		super.x += x;
		super.y += y;
	}
	
	/** 
	 * 
	 * applies boundaries to the window for the sprite
	 * @param windowWidth the width of the window
	 * @param windowHeight the height of the window
	 */
	public void applyWindowLimits(int windowWidth, int windowHeight) {
		x = Math.min(x,windowWidth-width);
		y = Math.min(y,windowHeight-height);
		x = Math.max(0,x);
		y = Math.max(0,y);
	}
	
	/**
	 * Returns the x-coordinate of the center of the sprite.
	 * 
	 * @return The center x-coordinate.
	 */
	public double getCenterX() {
	    return this.x + this.width / 2;
	}

	/**
	 * Returns the y-coordinate of the center of the sprite.
	 * 
	 * @return The center y-coordinate.
	 */
	public double getCenterY() {
	    return this.y + this.height / 2;
	}

	/**
	 * Sets the x-coordinate of the center of the sprite.
	 * Adjusts the sprite's x position so that the center is at the given value.
	 * 
	 * @param centerX The new center x-coordinate.
	 */
	public void setCenterX(double centerX) {
	    this.x = centerX - this.width / 2;
	}

	/**
	 * Sets the y-coordinate of the center of the sprite.
	 * Adjusts the sprite's y position so that the center is at the given value.
	 * 
	 * @param centerY The new center y-coordinate.
	 */
	public void setCenterY(double centerY) {
	    this.y = centerY - this.height / 2;
	}
	
	/**
	 * sets the x position of this sprite
	 * @param x the x-coordinate to set this sprite's position to
	 */
	public void setX(double x) {
		this.x = x;
	}
	
	/**
	 * gets the x position of this sprite
	 * @return x the x-coordinate of this sprite's position
	 */
	public double getX(double x) {
		return this.x;
	}
	
	/**
	 * sets the y position of this sprite
	 * @param y the y-coordinate to set this sprite's position to
	 */
	public void setY(double y) {
		this.y = y;
	}
	
	/**
	 * gets the y position of this sprite
	 * @return y the y-coordinate of this sprite's position
	 */
	public double getY(double y) {
		return this.y;
	}
	
	/**
	 * gets the image of this sprite
	 * @return the image of this sprite
	 */
	public PImage getImg() {
		return getImg();
	}
	
	/**
	 * sets the image of this sprite
	 * @param img the image to set this sprite to
	 */
	public void setImg(PImage img) {
		image = img;
	}
	
	/**
	 * changes whether or not this sprite is flipped
	 */
	public void toggleFlip() {
		isFlipped = !isFlipped;
	}
	
	/**
	 * sets this sprite's flip status
	 */
	public void setFlip(boolean isFlipped) {
		this.isFlipped = isFlipped;
	}
	
	/** 
	 * 
	 * draws the sprite on the screen according to its flipped status
	 * @param g the PApplet screen to draw on
	 */
	public void draw(PApplet g) {
		if (image != null) {
			
			g.pushMatrix();
			
			if (isFlipped) { //if going to the right
				g.translate((float)(x + width/2), (float)(y + height/2));
				g.scale(-1, 1);
				g.translate((float)(-(x + width/2)), (float)(-(y + height/2)));
			} 
			
			g.image(image,(float)x,(float)y,(float)width,(float)height);
			
			g.popMatrix();
			
		} else {
			g.fill(100);
			g.rect((float)x,(float)y,(float)width,(float)height);
		}
	}
	
	
}










