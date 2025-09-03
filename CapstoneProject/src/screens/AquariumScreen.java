package screens;


import java.awt.Point;
import java.awt.Rectangle;
import java.util.ArrayList;

import sprites.Decorations;
import sprites.Fish;

import core.DrawingSurface;
import processing.core.PImage;
import processing.core.PApplet;

/**
 * Displays the Aquarium screen and all bought/caught fishes and decorations
 */
public class AquariumScreen extends Screen {

	private DrawingSurface surface;
	private InventoryScreen invScreen;
	private Rectangle screenRect;
	
	private Rectangle backButton;
	
	private ArrayList<Fish> displayedFishes;
	private ArrayList<Decorations> displayedItems;
	

	/**
	 * Creates a new aquarium screen with a width of 800 and height of 600
	 * @param surface the drawing surface to be drawn on
	 * @param invscreen the inventory screen to pull information about bought decorations and caught fish
	 */
	public AquariumScreen(DrawingSurface surface, InventoryScreen invscreen) {
		super(800,600);
		this.surface = surface;
		invScreen = invscreen;
		screenRect = new Rectangle(80,0,SCREEN_WIDTH-150,SCREEN_HEIGHT);
		
		backButton = new Rectangle(20,20,70, 30);
		
		displayedFishes = invScreen.getCaughtFish();
		displayedItems = invScreen.getBoughtItems();
	}

	/**
	 * Spawns in all displayed fishes onto the screen
	 */
	public void spawnFishes() {
		
		if (displayedFishes != null) {
			for (int i = 0; i < displayedFishes.size(); i++) {
				Fish currFish = displayedFishes.get(i);
				currFish.moveToLocation((int)(80+(Math.random()*(SCREEN_WIDTH-150))), (int)(100+Math.random()*400));
			}
		}
	}
	
	/**
	 * Spawns in all bought decorations onto the screen
	 */
	public void spawnDecor() {
		
		if (displayedItems != null) {
			for (int i = 0; i < displayedItems.size(); i++) {
				Decorations currDeco = displayedItems.get(i);
				
				if (currDeco.getName().equals("Sandcastle")) {
					currDeco.setFrame(320, 390, 160, 160);
				} else if (currDeco.getName().equals("Seaweed")) {
					currDeco.setFrame(100, 410, 170, 170);
				} else if (currDeco.getName().equals("Coral")) {
					currDeco.setFrame(590, 410, 160, 160);
				}

			}
		}
		
	}

	/**
	 * Adds a Decoration to the displayedItems ArrayList
	 * @param d the Decoration to be added for display
	 */
	public void setDisplayedItems(Decorations d) {
		displayedItems.add(d);
	}
	
	public void setup() {
		spawnFishes();
		spawnDecor();
	}	
	
	public void switchedTo() {
		spawnFishes();
		spawnDecor();
	}
	
	public void draw() {
		
		// visuals
		surface.background(surface.loadImage("img/aquarium.png")); 
		
		surface.fill(150,150,200);
		surface.rect(backButton.x, backButton.y, backButton.width, backButton.height, 10, 10, 10, 10);
		surface.fill(0);
		String str = "Go fishing!";
		float w = surface.textWidth(str);
		surface.text(str, backButton.x+backButton.width/2-w/2, backButton.y+backButton.height/2);

		if (displayedItems != null) {
			for (Decorations d : displayedItems) {
				d.draw(surface);
			}
		}
		
		if (displayedFishes != null) {
			for (Fish f : displayedFishes) {
				f.draw(surface);
			}
		}
		
		// collisions
		for (Fish f : displayedFishes) {
			
			if (f.getSwimDir()) { //if swimming to the left
				f.swim();
			} else { //if swimming to the right
				f.swimBack();
			}
			if (!screenRect.intersects(f)) { // what happens when fish tries to leave screen
				// change direction of swim
				  f.toggleSwimDir();
			}
	
			    
		}


		
		
	}
	
	public void mousePressed() {
		Point p = surface.screenCoordinatesToDrawingCoordinates(new Point(surface.mouseX,surface.mouseY));

		if (backButton.contains(p)) {
			surface.switchScreen(ScreenSwitcher.FISHING_SCREEN);
		}
	}
	

}

