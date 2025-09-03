package screens;



import java.awt.Point;
import java.awt.Rectangle;

import core.DrawingSurface;
import processing.core.PFont;
import processing.core.PImage;

/**
 * Displays the Menu screen, including the start button, instructions, and credits
 */
public class MenuScreen extends Screen {

	private DrawingSurface surface;
	
	private Rectangle button;
	private Rectangle button2;
	private Rectangle button3;
	private Rectangle xRect;
	private Rectangle xRect2;
	
	private PImage credits;
	private PImage howToPlay;
	private boolean showCredits = false;
	private boolean showHowTo = false;

	/**
	 * Creates a new menu screen with a width of 800 and height of 600
	 * @param surface the drawing surface to be drawn on
	 */
	public MenuScreen(DrawingSurface surface) {
		super(800,600);
		this.surface = surface;
		
		button = new Rectangle(800/2-100,600/2-50,200,100);
		
		button2 = new Rectangle(800-60, 10, 50, 30);
		
		button3 = new Rectangle (10, 10, 75, 30);
		
		
	}


	public void draw() {
		surface.background(surface.loadImage("img/menu.png"));
		PFont font = surface.createFont("doc/BubbleBobble-MVpLp.otf", 14);
		
		// start
		surface.textFont(font);
		surface.fill(243,210,217);
		surface.rect(button.x, button.y, button.width, button.height, 10, 10, 10, 10);
		surface.fill(0);
		String str = "Start";
		float w = surface.textWidth(str);
		surface.text(str, button.x+button.width/2-w/2, button.y+button.height/2);
		
		// credits
		surface.fill(243,210,217);
		surface.rect(button2.x, button2.y, button2.width, button2.height, 10, 10, 10, 10);
		surface.fill(0);
		String str2 = "Credits";
		float w2 = surface.textWidth(str2);
		surface.text(str2, button2.x+button2.width/2-w2/2, button2.y+button2.height/2);
		
		// how to
		surface.fill(243,210,217);
		surface.rect(button3.x, button3.y, button3.width, button3.height, 10, 10, 10, 10);
		surface.fill(0);
		String str3 = "How To Play";
		float w3 = surface.textWidth(str3);
		surface.text(str3, button3.x+button3.width/2-w3/2, button3.y+button3.height/2);
		
		
		if (showCredits == true) {
			credits = surface.loadImage("img/credits.png");
			credits.resize(500,0);
			surface.image(credits, 150, 75);
			
			PImage x = surface.loadImage("img/X.png");
			x.resize(30, 0);
			surface.image(x,  615,  72);
			xRect = new Rectangle(615, 72, 30, 30);
			
			 surface.fill(48,137,165);
			 surface.textSize(14);
			 surface.textAlign(surface.LEFT);
			 surface.text("• Ranya: InventoryScreen, Screen, ShopScreen, \nDecorations, wallet, buttons, drawing\n(ocean, player, decor, shop, net, how to/credit)", 270, 235);
			 surface.text("• Zoya: Aquarium Screen, Menu Screen, Player,\nSprite, ScreenSwitcher, aquarium fish movement,\njellyfish, drawing (menu bg & aquarium)", 270, 325);
			 surface.text("• Rishika: DrawingSurface, FishingScreen, Net,\nFish, Main, drawing all fish and jellyfish", 270, 415);
			 
		}
		
		else if (showHowTo == true) {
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
		
		

		
		
	}
	
	public void mousePressed() {
		Point p = surface.screenCoordinatesToDrawingCoordinates(new Point(surface.mouseX,surface.mouseY));
		if (button.contains(p))
			surface.switchScreen(ScreenSwitcher.FISHING_SCREEN);
		else if (button2.contains(p)) {
			showCredits = true;
		}
		else if (showCredits && xRect != null && xRect.contains(p)) {
			showCredits = false;
		}
		else if (button3.contains(p)) {
			showHowTo = true;
		}
		else if (showHowTo && xRect2 != null && xRect2.contains(p)) {
			showHowTo = false;
		}
	}
	

}

