package screens;



import java.awt.Point;
import java.awt.Rectangle;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

import sprites.Player;
import sprites.Fish;
import sprites.Net;

import core.DrawingSurface;
import processing.core.PApplet;
import processing.core.PImage;

/**
 * Displays the Fishing screen with the player, ocean, and net
 */
public class FishingScreen extends Screen {
	
	private static final int DOWN_ARROW = 40;
	private static final int MAX_HOLD_TIME = 5000;
	private boolean isholdingDown = false;
	private int holdStart = 0;
	private int wallet = 0;
	private boolean showHowTo = false;
	private boolean showJellyMsg = false;
	private int jellyMsgTime = 0;
	private PImage howToPlay;


	private DrawingSurface surface;
	private Rectangle screenRect;
	private InventoryScreen inventory;
	
	private Player player;
	private Net net;
	private ArrayList<Fish> lakeFishes = new ArrayList<>();
	private ArrayList<Fish> caughtFish = new ArrayList<>();
	
	private Rectangle button1;
	private Rectangle button2;
	private Rectangle button3;
	private Rectangle button4;
	private Rectangle xRect2;

	private Rectangle restartButton;
	private boolean showRestartButton = false;
	

	

	/**
	 * Initializes the fishing screen
	 * @param surface the DrawingSurface object initialize as surface
	 */
	public FishingScreen(DrawingSurface surface) {
		super(800,600);
		this.surface = surface;
		screenRect = new Rectangle(30,0,SCREEN_WIDTH-70,SCREEN_HEIGHT-30);
		lakeFishes = new ArrayList<Fish>();
		caughtFish = new ArrayList<Fish>();
		button1 = new Rectangle(700,20,70,30);
		button2 = new Rectangle(600,20,70,30);
		button3 = new Rectangle(130,20,70,30);
		button4 = new Rectangle(30,20,70,30);
		restartButton = new Rectangle(SCREEN_WIDTH / 2 - 50, SCREEN_HEIGHT - 60, 100, 40);

	}
	
	/**
	 * adds a fish object to caughtFish
	 * @param fish the fish to add
	 */
	public void addCaughtFish(Fish fish) {
        caughtFish.add(fish);

        
        // adding money
        int minSize = 50;
        int maxSize = 100;
        int size = fish.getSize();
        
        size = Math.max(minSize, Math.min(size, maxSize));
        double x = (double)(size - minSize) / (maxSize - minSize);
        int moneyAdd = 1 + (int)(x * 4 + .5);
        wallet += moneyAdd;
    }
	
	/**
	 * Gets all the fishes caught in the lake
	 * @return all Fish in the caughtFish ArrayList
	 */
	public ArrayList<Fish> getCaughtFish() {
        return caughtFish;
    }
		
	/**
	 * Spawns the player onto the screen
	 */
	public void spawnNewPlayer() {
		player = new Player(surface.loadImage("img/player.png"), SCREEN_WIDTH/2-50,SCREEN_HEIGHT/2-Player.PLAYER_HEIGHT+75);
	}
	
	/**
	 * Spawns the net onto the screen
	 */
	public void spawnNewNet() {
		net = new Net(surface.loadImage("img/net.png"), SCREEN_WIDTH/2-Net.NET_SIZE,SCREEN_HEIGHT/2);
	}
	/**
	 * Spawns a new fish onto the screen of a random size, depth, and species
	 */
	public void spawnNewFish() {
		
			//random size
			int[] sizes = {50, 75, 100};
		    int sizesRandomIndex = (int)(Math.random() * sizes.length);
			int size = sizes[sizesRandomIndex];
			
			//random depth
			int y = 360 + (int)(Math.random() * 190);
			
			//x-pos fixed
			int x = SCREEN_WIDTH + (int)(Math.random() * 450);
			
			
			//species
			String[] speciesList = {"bluetang", "clownfish", "emperorangelfish", "jellyfish"};
		    int speciesIndex = (int)(Math.random() * speciesList.length);
		    String species = speciesList[speciesIndex];
			
		    PImage fishImg = surface.loadImage("img/" + species + ".png");

			Fish fish = new Fish(fishImg, x, y, size, size, species);
			lakeFishes.add(fish);
		
		
	}
	
	/**
	 * Gets the amount of money in the wallet
	 * 
	 * @return the wallet field
	 */
	public int getWallet() {
		return wallet;
	}
	
	/**
	 * deducts a specified amount of money from wallet, called after selling fish and buying decorations.
	 * @param amt the amount to be deducted
	 */
	public void removeFromWallet(int amt) {
		if ((wallet-amt) >= 0) {
			wallet -= amt;
		} else {
			wallet = 0;
		}
	}
	
	/**
	 * adds a specified amount of money to wallet, called after catching fish.
	 * @param amt the amount of money to be added
	 */
	public void addToWallet(int amt) {
		wallet += amt;
	}
	
	/**
	 * removes all money from wallet, called when a jellyfish is caught
	 */
	public void zeroWallet() {
		wallet = 0;
	}
	
	
	/**
	 * calls spawn for a new player, net, and 5 new fish
	 */
	public void setup() {
		spawnNewPlayer();
		spawnNewNet(); 
		net.setFishingScreen(this);
	}
	
	/**
	 * spawns 10 new fish when switched to this screen
	 */
	public void switchedTo() {
		lakeFishes.removeAll(lakeFishes);
		for (int f = 0; f<10; f++) {	
			spawnNewFish();
		}
	}

	public void draw() {
		
		// visual
		surface.background(surface.loadImage("img/fishingbg.png"));
		
		
		for(Fish f: lakeFishes) {
			
			f.draw(surface);
			f.swim(); //action
		}
		
		
		
		if (!showRestartButton) {
		    boolean allOffscreen = true;
		    for (Fish f : lakeFishes) {
		        if (f.getX() + f.getWidth() >= 0) {
		            allOffscreen = false;
		            break;
		        }
		    }
		    if (allOffscreen) {
		        showRestartButton = true;
		    }
		}
		
		player.draw(surface);
		net.draw(surface);

		//Aquarium button
		surface.fill(150,150,200);
		surface.rect(button1.x, button1.y, button1.width, button1.height, 10, 10, 10, 10);
		surface.fill(0);
		String str1 = "Aquarium";
		float w1 = surface.textWidth(str1);
		surface.text(str1, button1.x+button1.width/2-w1/2, button1.y+button1.height/2);
		
		//Inventory button
		surface.fill(150,150,200);
		surface.rect(button2.x, button2.y, button2.width, button2.height, 10, 10, 10, 10);
		surface.fill(0);
		String str2 = "Inventory";
		float w2 = surface.textWidth(str2);
		surface.text(str2, button2.x+button2.width/2-w2/2, button2.y+button2.height/2);
		
		//Shop button
		surface.fill(150,150,200);
		surface.rect(button3.x, button3.y, button3.width, button3.height, 10, 10, 10, 10);
		surface.fill(0);
		String str3 = "Shop";
		float w3 = surface.textWidth(str3);
		surface.text(str3, button3.x+button3.width/2-w3/2, button3.y+button3.height/2);
		
		surface.fill(150,150,200);
		surface.rect(button4.x, button4.y, button4.width, button4.height, 10, 10, 10, 10);
		surface.fill(0);
		String str4 = "How To Play";
		float w4 = surface.textWidth(str4);
		surface.text(str4, button4.x+button4.width/2-w4/2, button4.y+button4.height/2);
		
		//wallet
		surface.fill(0);
        surface.textSize(18);
        surface.textAlign(PApplet.CENTER);
        surface.text("Wallet: $" + wallet, SCREEN_WIDTH / 2, 50);
		
		// events
        if (showHowTo == true) {
			howToPlay = surface.loadImage("img/how_to_play.png");
			howToPlay.resize(625, 0);
			surface.image(howToPlay, 100, 12);
			
			 surface.fill(48,137,165);
			 surface.textSize(14);
			 surface.textAlign(surface.LEFT);

			 surface.text("• Hold the down arrow to lower net and catch fish", 270, 235);
			 surface.text("• The larger the fish, the more money earned", 270, 255);
			 surface.text("• Watch out for the jellyfish! They empty your wallet!", 270, 275);
			 surface.text("• View your fish in your aquarium & buy decorations!", 270, 295);
			 surface.text("• Sell fish in inventory. All fish sell for $2.", 270, 315);

			    
			 surface.text("Buttons:", 270, 355);
			 surface.text("• Aquarium – View your fish & decorations", 270, 375);
			 surface.text("• Inventory – Sell fish and see stats", 270, 395);
			 surface.text("• Shop – Buy decorations & upgrades", 270, 415);
			 surface.text("• Fishing – Go back to fishing", 270, 435);
			    
			PImage x = surface.loadImage("img/X.png");
			x.resize(30, 0);
			surface.image(x,  615,  72);
			xRect2 = new Rectangle(615, 72, 30, 30);
		}
        
        if(caughtFish.size()>5) {
			for (Fish fish: lakeFishes) {
			fish.setVelocity(4+Math.random() * 2);
			}
		}
        
		if (surface.isPressed(DOWN_ARROW)) { //move net down
			if (!isholdingDown) {
				isholdingDown = true;
				holdStart = surface.millis();
			}
			if (surface.millis() - holdStart < MAX_HOLD_TIME) {
				net.lower();
			}
		} else {
			isholdingDown = false; 
		}
		
		if (surface.isPressed(KeyEvent.VK_LEFT)) { //move player and net left
			player.move(-1);
			net.shift(-1);
		}
		if (surface.isPressed(KeyEvent.VK_RIGHT)) { //move player and net right
			player.move(1);
			net.shift(1);
		}
		
		if (!screenRect.intersects(net) || !screenRect.intersects(player) || net.act(lakeFishes)) { // net or player touches edge of screen or fish, return to start position
			net.moveToLocation(SCREEN_WIDTH/2-Net.NET_SIZE,SCREEN_HEIGHT/2);
			player.moveToLocation(SCREEN_WIDTH/2-50,SCREEN_HEIGHT/2-Player.PLAYER_HEIGHT+75);
		}
		
		if (showJellyMsg) {
		    int elapsed = surface.millis() - jellyMsgTime;
		    if (elapsed < 3000) { // Show for 3 seconds
		        surface.fill(255, 182, 193); // Light pink color
		        surface.rect(SCREEN_WIDTH/2 - 150, 100, 300, 50, 10);
		        surface.fill(0);
		        surface.textAlign(PApplet.CENTER, PApplet.CENTER);
		        surface.textSize(16);
		        surface.text("Uh oh! You caught a jellyfish!", SCREEN_WIDTH/2, 125);
		    } else {
		    	showJellyMsg = false;
		    }
		}
		    
		if (showRestartButton) {
		    surface.fill(100, 200, 100);
		    surface.rect(restartButton.x, restartButton.y, restartButton.width, restartButton.height, 10);
		    surface.fill(0);
		    surface.textAlign(PApplet.CENTER, PApplet.CENTER);
		    surface.text("Fish again!", restartButton.x + restartButton.width / 2, restartButton.y + restartButton.height / 2);
		}

	}
	
	/**
	 * Allows jellyfish warning message to be shown
	 */
	public void triggerJellyMsg() {
		showJellyMsg = true;
		jellyMsgTime = surface.millis();
	}

	
	public void mousePressed() {
		Point p = surface.screenCoordinatesToDrawingCoordinates(new Point(surface.mouseX,surface.mouseY));
		
		if (button1.contains(p)) {
			surface.switchScreen(ScreenSwitcher.AQUARIUM_SCREEN);
		}
		if(button2.contains(p)) {
			surface.switchScreen(ScreenSwitcher.INVENTORY_SCREEN);
		}
		if(button3.contains(p)) {
			surface.switchScreen(ScreenSwitcher.SHOP_SCREEN);
		}
		if (showRestartButton && restartButton.contains(p)) {
		    lakeFishes.clear();
		    for (int i = 0; i < 10; i++) {
		        spawnNewFish();
		    }
		    showRestartButton = false;
		    
		    spawnNewNet();
	        spawnNewPlayer();
	        net.setFishingScreen(this);

		}
		if (button4.contains(p)) {
			showHowTo = true;
		}
		else if (showHowTo && xRect2 != null && xRect2.contains(p)) {
			showHowTo = false;
		}
		
	}
	
	
	

	

}

