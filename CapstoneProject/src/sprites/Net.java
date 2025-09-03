package sprites;
import java.awt.geom.Rectangle2D;
import java.util.List;
//import zlou592.shapes.Rectangle;
import processing.core.PImage;
import sprites.Fish;
import screens.FishingScreen;


/**
 * 
 * contains information and visuals for net which is displayed in the fishing
 * screen and moves down to catch fish.
 * 
 * @author Rishika
 * @version 5/4/25
 */
public class Net extends Sprite {
	
	public static final int NET_SIZE = 60;
	private double velocity;
	private FishingScreen fishingScreen;

	/**
	 * 
	 * Initializes net position and velocity
	 */
	public Net(PImage img, int x, int y) {
		super(img, x, y, NET_SIZE+20, NET_SIZE);
		this.x = x;
		this.y = y;
		this.velocity = 3;
	}
	
	/**
	 * Sets the fishing screen
	 * @param screen the screen to set fishing screen to
	 */
	public void setFishingScreen(FishingScreen screen) {
        this.fishingScreen = screen;
    }
	
	/**
	 * Makes net move left or right across the window with player
	 * @param dir -1 for left, 1 for right
	 * 
	 */
	public void shift(int dir) {
		if (dir == -1) {
			x = x - 5;
		}
		if (dir == 1) {
			x = x + 5;
		}
	}

	/**
	 * Moves the net downwards
	 */
	public void lower() {
		setY(getY()+velocity);
	}
	
	/** 
	 * Moves the net down while the user is holding the down arrow key and
	 * determines action for interaction with fish
	 * 
	 * @return true if this net touches a fish
	 */
	public boolean act(List<Fish> fishes) {
		
		
		
		for (int i = fishes.size() - 1; i >= 0; i--) {
			Fish f = fishes.get(i);
			Rectangle2D.Double slay = (Rectangle2D.Double) f;

			
			if(slay.intersects(new Rectangle2D.Double(getX(),getY(),NET_SIZE, NET_SIZE))) {
				if (!f.getSpecies().equals("jellyfish")) { // if its a normal fish
					f.fishCaught(f);
					fishingScreen.addCaughtFish(f);
					fishes.remove(i);
					return true;
				}
				else { // if its a jellyfish
					fishingScreen.zeroWallet();
					fishingScreen.triggerJellyMsg();
					fishes.remove(i);
					return true;
				}
			}
			
			
		}
		
		return false;
		
	}
}
