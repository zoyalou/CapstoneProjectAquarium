package screens;



import java.awt.Point;
import java.awt.Rectangle;
import java.util.ArrayList;

import core.DrawingSurface;
import processing.core.PApplet;
import processing.core.PImage;
import sprites.Decorations;

/**
 * Displays the Shop screen and all available decorations for the aquarium
 */
public class ShopScreen extends Screen {

	private DrawingSurface surface;
	private FishingScreen fishScr;
	
	private Rectangle button;
	private Rectangle directions;
	
	private ArrayList<Decorations> availableItems;
	private ArrayList<Decorations> boughtItems;
	
	private PImage shopSign;
	private PImage plantDec;
	private PImage shelf;
	

	private String purchaseMessage;
	private long messageTime;
	private static final int MESSAGE_TIME = 1000;
	
	/**
	 * Creates a new shop screen containing information on available and bought items
	 * @param surface the drawing surface to be drawn on
	 * @param fishScr the fishing screen to pull information on how much money the user has
	 */
	public ShopScreen(DrawingSurface surface, FishingScreen fishScr) {
		super(800,600);
		this.surface = surface;
		this.fishScr = fishScr;
		
		button = new Rectangle(20,20,70, 30);
		directions = new Rectangle(620, 80, 160, 50);
		
		this.surface = surface;
		this.availableItems = new ArrayList<Decorations>();
		this.boughtItems = new ArrayList<Decorations>();

	}

	public void setup() {
		shopSign = surface.loadImage("img/shopsign.png");
		shopSign.resize(225,0);
		
		plantDec = surface.loadImage("img/plantdec.png");
		plantDec.resize(225,0);
		
		shelf = surface.loadImage("img/shelf.png");
		shelf.resize(700, 450);
		PImage sandcastleImg = surface.loadImage("img/sandcastle.png");
		PImage seaweedImg = surface.loadImage("img/seaweed.png");
		PImage coralImg = surface.loadImage("img/coral.png");

		availableItems.add(new Decorations(sandcastleImg, 100, 300, 100, "Sandcastle"));
		availableItems.add(new Decorations(seaweedImg, 300, 300, 15, "Seaweed"));
		availableItems.add(new Decorations(coralImg, 500, 300, 25, "Coral"));
	}
	
	/**
	 * Gets all bought items
	 * @return an ArrayList of all Decorations in the boughtItems ArrayList
	 */
	public ArrayList<Decorations> getBoughtItems() {
		return boughtItems;
	}

	
	public void draw() {
		
		surface.fill(150,150,200);
		surface.background(196,164,132);   
		surface.rect(button.x, button.y, button.width, button.height, 10, 10, 10, 10);
		surface.fill(0);
		String str = "Go fishing!";
		float w = surface.textWidth(str);
		surface.text(str, button.x+button.width/2-w/2, button.y+button.height/2);

		
		surface.fill(255, 255, 230); 
		surface.stroke(200, 160, 0); 
		surface.strokeWeight(3);
		surface.rect(SCREEN_WIDTH-170, 20, 140, 40, 10);
		surface.fill(0);
		surface.textSize(18);
		surface.textAlign(PApplet.LEFT);
		surface.text("Wallet: $" + fishScr.getWallet(), 650, 45);
		
		surface.image(shopSign, SCREEN_WIDTH/2 - shopSign.width/2, 0);
		surface.image(plantDec, 50, 0);
		surface.image(shelf, SCREEN_WIDTH/2-shelf.width/2, SCREEN_HEIGHT-shelf.height);
		
		surface.fill(250);
		surface.rect(directions.x, directions.y, directions.width, directions.height, 10);
		surface.fill(0);
		surface.textSize(11);
		surface.textAlign(PApplet.CENTER, PApplet.CENTER);
		surface.text("Click a decoration to buy!", directions.x + directions.width / 2, directions.y + directions.height / 2);
		
		for (Decorations d : availableItems) {
			d.draw(surface);
			
			surface.fill(0);
		    surface.textAlign(PApplet.CENTER);
		    surface.textSize(12);
		    surface.text("$" + d.getPrice(), (float) (d.getX() + d.getWidth()/2), (float) (d.getY() + d.getHeight() + 15));
		}
		if (purchaseMessage != null) {
	        surface.fill(0);
	        surface.textSize(24);
	        surface.textAlign(PApplet.CENTER);
	        surface.text(purchaseMessage, SCREEN_WIDTH / 2, SCREEN_HEIGHT - 50);
		}
		
		
		
	}
	
	public void mousePressed() {
		for (int i = 0; i < availableItems.size(); i++) {
			Decorations d = availableItems.get(i);
			if (d.contains(surface.mouseX, surface.mouseY)) {
				d.buy(); 
				buy(d);  
				break;
			}
		}
		
		Point p = surface.screenCoordinatesToDrawingCoordinates(new Point(surface.mouseX,surface.mouseY));

		if (button.contains(p)) {
			surface.switchScreen(ScreenSwitcher.FISHING_SCREEN);
		}
	}
	
	/**
	 * Looks through the availableItems ArrayList, removes item from availableItems
	 * and adds item to aquarium
	 * 
	 * @param item The item to be bought
	 */
	public void buy(Decorations item) {
		int price = item.getPrice();
	    
	    if (fishScr.getWallet() >= price) {
	        fishScr.removeFromWallet(price);
	        boughtItems.add(item);
	        availableItems.remove(item);
	        purchaseMessage = item.getName() + " was bought! $" + price + " deducted. See it displayed in your aquarium!";
	    } else {
	        purchaseMessage = "Not enough money to buy " + item.getName() + "!";
	    }
	    
	    messageTime = System.currentTimeMillis();
		
	}
	

}

