package screens;

import java.awt.Point;
import java.awt.Rectangle;
import java.util.ArrayList;

import core.DrawingSurface;
import processing.core.PImage;
import sprites.Decorations;
import sprites.Fish;

/**
 * Displays the Inventory screen and all caught fishes and amount of money
 * currently in the wallet
 */
public class InventoryScreen extends Screen {

	private DrawingSurface surface;
	private FishingScreen fishscreen;
	private ShopScreen shopscreen;

	private Rectangle backButton;
	private Rectangle sellButton;

	private ArrayList<Fish> caughtFish;
	private ArrayList<Fish> screenFishes;
	private ArrayList<Decorations> boughtItems;

	private PImage clownfishImage;
	private PImage bluetangImage;
	private PImage emperorangelfishImage;
	

	/**
	 * Creates a new inventory screen with a width of 800 and height of 600
	 * 
	 * @param surface the drawing surface on which to draw on
	 * @param fishscreen the fish screen on which to pull information about caught fishes
	 * @param shopscreen the shop screen on which to pull information about bought items
	 */
	public InventoryScreen(DrawingSurface surface, FishingScreen fishscreen, ShopScreen shopscreen) {
		super(800, 600);
		this.surface = surface;
		this.fishscreen = fishscreen;
		this.shopscreen = shopscreen;

		caughtFish = fishscreen.getCaughtFish();
		screenFishes = new ArrayList<Fish>();
		boughtItems = shopscreen.getBoughtItems();

		backButton = new Rectangle(20, 20, 80, 30);
		sellButton = new Rectangle(120, 560, 150, 30);
		
		
	}
	
	/**
	 * Sets fish images to their respective fields
	 * 
	 * @param clownfishImage a clownfish image
	 * @param bluetangImage a blue tang image
	 * @param emperorangelfishImage an emperor angelfish image
	 */
	public void setFishImages(PImage clownfishImage, PImage bluetangImage, PImage emperorangelfishImage) {
        this.clownfishImage = clownfishImage;
        this.bluetangImage = bluetangImage;
        this.emperorangelfishImage = emperorangelfishImage;
    }

	
	/**
	 * Spawns in all caught fishes onto the screen
	 */
	public void spawnFishes() {
		
		if (caughtFish != null) {
			for (int i = 0; i < caughtFish.size(); i++) {
				Fish currFish = caughtFish.get(i);
				Fish screenFish = new Fish(currFish.getImage(), (int)currFish.getX(), (int)currFish.getY(), currFish.getSize(), currFish.getSize(), currFish.getSpecies());
				
				// set y coordinate for species
				if (currFish.getSpecies() == "clownfish") {
					screenFish.setCenterY(270);
				} else if (currFish.getSpecies() == "emperorangelfish") {
					screenFish.setCenterY(384);
				} else if (currFish.getSpecies() == "bluetang") {
					screenFish.setCenterY(500);
				}
				
				// set x coordinate for size
				if (currFish.getSize() == 50) {
					screenFish.setCenterX(110);
				} else if (currFish.getSize() == 75) {
					screenFish.setCenterX(220);
				} else if (currFish.getSize() == 100) {
					screenFish.setCenterX(325);
				}
				
				screenFishes.add(screenFish);
				
			}
		}
	}
	
	/**
	 * Spawns in all bought decorations onto the screen
	 */
	public void spawnDecor() {
		
		if (boughtItems != null) {
			for (int i = 0; i < boughtItems.size(); i++) {
				Decorations currDeco = boughtItems.get(i);
				
				if (currDeco.getName().equals("Sandcastle")) {
					currDeco.setFrame(455, 210, 120, 120);
				} else if (currDeco.getName().equals("Seaweed")) {
					currDeco.setFrame(595, 285, 150, 150);
				} else if (currDeco.getName().equals("Coral")) {
					currDeco.setFrame(430, 380, 170, 170);
				}

			}
		}
		
	}

	public void draw() {
		surface.background(surface.loadImage("img/inventory.png"));

		surface.fill(0);

		// back button
		surface.fill(150, 150, 200);
		surface.rect(backButton.x, backButton.y, backButton.width, backButton.height, 10);
		surface.fill(0);
		surface.textSize(16);
		surface.text("Back", backButton.x + 15, backButton.y + 20);

		// wallet
		surface.textSize(20);
		surface.text("Wallet: $" + fishscreen.getWallet(), 650, 50);

		// sell fish button
		surface.fill(243,210,217);
		surface.rect(sellButton.x, sellButton.y, sellButton.width, sellButton.height, 10);
		surface.fill(0);
		surface.textSize(16);
		surface.text("Sell All Fish", sellButton.x + 15, sellButton.y + 20);

		 int gridStartX = 75;
	     int gridStartY = 240;
	     int cellWidth = 100;  
	     int cellHeight = 100; 
	     
	     int visualBoxOffsetX = 15;
	     int visualBoxOffsetY = 15;
	     int visualBoxWidth = 60;
	     int visualBoxHeight = 60;
	     int gapBetweenBoxAndTag = 3;
	     int tagWidth = 60;
	     int tagHeight = 20;
//
		String[] speciesOrder = { "clownfish","emperorangelfish" , "bluetang", };
		int[] sizesOrder = { 50, 75, 100 };
		int[][] fishCounts = new int[speciesOrder.length][sizesOrder.length];

		// Count the fish
		for (Fish f : caughtFish) {
            String species = f.getSpecies();
            int size = f.getSize();

            for (int i = 0; i < speciesOrder.length; i++) {
                if (speciesOrder[i].equals(species)) {
                    for (int j = 0; j < sizesOrder.length; j++) {
                        if (sizesOrder[j] == size) {
                            fishCounts[i][j]++;
                            break;
                        }
                    }
                    break;
                }
            }
        }
		
		for (int i = 0; i < speciesOrder.length; i++) {
            for (int j = 0; j < sizesOrder.length; j++) {
            	int cellBaseY = 0;
            	if (i == 0) {
            		 cellBaseY = gridStartY + i * cellHeight - 15; 
            	}
            	else if (i == 2) {
            		 cellBaseY = gridStartY + i * cellHeight + 15; 
            	} else {
            		 cellBaseY = gridStartY + i * cellHeight;
            	}
                int cellBaseX = gridStartX + j * cellWidth;
                int count = fishCounts[i][j];

                // display fish
                if (count > 0) {
	            	float visualBlueBoxGuideX = cellBaseX + visualBoxOffsetX;
	                float visualBlueBoxGuideY = cellBaseY + visualBoxOffsetY ;
	                float tagGuideX = visualBlueBoxGuideX ;
	                float tagGuideY = visualBlueBoxGuideY + visualBoxHeight +gapBetweenBoxAndTag;
	                surface.fill(0);
	                surface.textSize(14);
	                surface.textAlign(DrawingSurface.CENTER, DrawingSurface.CENTER); 
	                
	                float textCenterX = tagGuideX + tagWidth / 2.0f;
	                float textCenterY = tagGuideY + tagHeight / 2.0f;
	                surface.text(count, textCenterX, textCenterY); //count shown
	                
	                surface.textAlign(DrawingSurface.LEFT, DrawingSurface.BASELINE);
                }
            }
        }

		
		//display fish
		if (screenFishes != null) {
			for (Fish f : screenFishes) {
				f.draw(surface);
			}
		}

		// display decorations
		if (boughtItems != null) {
			for (Decorations d : boughtItems) {
				d.draw(surface);
			}
		}
		
		}

	public void switchedTo() {
		spawnFishes();
		spawnDecor();
	}
	
	public void mousePressed() {
		Point p = surface.screenCoordinatesToDrawingCoordinates(new Point(surface.mouseX, surface.mouseY));
		if (backButton.contains(p)) {
			surface.switchScreen(ScreenSwitcher.FISHING_SCREEN);
		} else if (sellButton.contains(p)) {
			int numFish = caughtFish.size();
			if (numFish > 0) {
				fishscreen.addToWallet(numFish * 2);
				screenFishes.clear(); // remove all fish from inventory and aquarium
				caughtFish.clear();
			}
		}
	}

	/**
	 * Adds the fish passed to the ArrayList caughtFishes
	 * 
	 * @param fish The fish to be added to the ArrayList caughtFishes
	 */
	public void addFish(Fish fish) {
		caughtFish.add(fish);
	}

	/**
	 * @return all the fish in the ArrayList caughtFish
	 */
	public ArrayList<Fish> getCaughtFish() {
		return caughtFish;
	}

	/**
	 * @return all the items in the ArrayList boughtItems
	 */
	public ArrayList<Decorations> getBoughtItems() {
		return boughtItems;
	}

}
