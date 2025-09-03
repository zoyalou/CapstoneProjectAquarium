package core;



import java.awt.Point;
import java.util.ArrayList;

import processing.core.PApplet;
import processing.core.PImage;
import screens.FishingScreen;
import screens.MenuScreen;
import screens.ShopScreen;
import sprites.Fish;
import screens.Screen;
import screens.ScreenSwitcher;
import screens.InventoryScreen;
import screens.AquariumScreen;
/**
This class extends PApplet and controls which screen the player sees based on their actions. It also monitors which buttons are pressed and how the mouse is behaving in order for the user to be able to interact with the game.  
@author Rishika
@version 5-4-2025
*/
public class DrawingSurface extends PApplet implements ScreenSwitcher {

	public float ratioX, ratioY;
	private ArrayList<Integer> keys;
	private Screen activeScreen;
	private ArrayList<Screen> screens;
	
	 private PImage clownfishImage;
	 private PImage bluetangImage;
	 private PImage emperorangelfishImage;

	/**
	 * Creates a default instance of the DrawingSurface. 

	 */
	public DrawingSurface() {
		
		screens = new ArrayList<Screen>();
		keys = new ArrayList<Integer>();
		
		clownfishImage = null;
        bluetangImage = null;
        emperorangelfishImage = null;

		MenuScreen screen1 = new MenuScreen(this);
		screens.add(screen1);
		
		FishingScreen screen2 = new FishingScreen(this);
		screens.add(screen2);
		
		ShopScreen screen3 = new ShopScreen(this, screen2);
		screens.add(screen3);
		
		InventoryScreen screen4 = new InventoryScreen(this, screen2, screen3);
		screens.add(screen4);
		
		AquariumScreen screen5 = new AquariumScreen(this, screen4);
		screens.add(screen5);

		
		activeScreen = screens.get(0);
	}
	
	/**
	 * Sets the size of the game screen.
	 */
	public void settings() {
		setSize(800,600);
	}
	
	/**
	 * Sets up the processing of screens and initializes their set up process.
	 */
	public void setup() {
		 clownfishImage = loadImage("img/clownfish.png");
	        bluetangImage = loadImage("img/bluetang.png");
	        emperorangelfishImage = loadImage("img/emperorangelfish.png");
	        
	        ((InventoryScreen) screens.get(3)).setFishImages(clownfishImage, bluetangImage, emperorangelfishImage);

		for (Screen s : screens)
			s.setup();
	}
	
	/**
	 * Draws the active screen according the the scale of screen.
	 */
	public void draw() {
		ratioX = (float)width/activeScreen.SCREEN_WIDTH;
		ratioY = (float)height/activeScreen.SCREEN_HEIGHT;

		push();
		
		scale(ratioX, ratioY);
		
		activeScreen.draw();
		
		pop();
	}
	
	/**
	 * Draws the active screen according the the scale of the screen given.
	 */
	public void keyPressed() {
		if (!keys.contains(keyCode))
			keys.add(keyCode);
		if (key == ESC)  // This prevents a processing program from closing on escape key
			key = 0;
	}

	/**
	 * Dictates what the program should do when the key is released. 
	 */
	public void keyReleased() {
		while(keys.contains(keyCode))
			keys.remove(Integer.valueOf(keyCode));
		
	}

	/**
	 * Checks if keys are pressed based on their integer code.
	 */
	public boolean isPressed(Integer code) {
	    return keys.contains(code);
	}
	
	/**
	 * Checks if keys are pressed based on their integer code.
	 */
	public void mousePressed() {
		activeScreen.mousePressed();
	}
	
	/**
	 * Checks if the mouse has moved on the active screen.
	 */
	public void mouseMoved() {
		activeScreen.mouseMoved();
	}
	
	/**
	 * Checks if the mouse has been dragged on the active screen.
	 */
	public void mouseDragged() {
		activeScreen.mouseDragged();
	}
	
	/**
	 * Checks if the mouse has been released on the active screen.
	 */
	public void mouseReleased() {
		activeScreen.mouseReleased();
	}
	
	/**
	 * Draws the coordinates on to the screen. 
	 * @return Will return the point where the drawing Coordinates are placed. 
	 */
	public Point drawingCoordinatesToScreenCoordinates(Point drawing) {
		return new Point((int)(drawing.getX()*ratioX), (int)(drawing.getY()*ratioY));
	}

	public Point screenCoordinatesToDrawingCoordinates(Point screen) {
		return new Point((int)(screen.getX()/ratioX) , (int)(screen.getY()/ratioY));
	}

	
	/**
	 * Overrides the switch screen method and helps toggles back and forth the newly activated screens.
	 * @param i the constant for the screen to switch to
	 */
	@Override
	public void switchScreen(int i) {
		activeScreen = screens.get(i);
		activeScreen.switchedTo();
	}

}
