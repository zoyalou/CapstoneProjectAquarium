package screens;

/**
 * Displays a screen
 */
public abstract class Screen {

	public final int SCREEN_WIDTH, SCREEN_HEIGHT;
	
	public Screen(int width, int height) {
		this.SCREEN_WIDTH = width;
		this.SCREEN_HEIGHT = height;
	}
	
	/**
	 * The statements in the setup() function execute once when the program begins
	 */
	public void setup() {
		
	}
	
	/**
	 * The statements in draw() are executed until the 
	 * program is stopped. Each statement is executed in sequence and 
	 * after the last line is read, the first line is executed again.
	 */
	public void draw() {
		
	}
	
	/**
	 * Executes when mouse is pressed
	 */
	public void mousePressed() {
		
	}
	
	/**
	 * Executes when mouse is moved
	 */
	public void mouseMoved() {
		
	}
	
	/**
	 * Executes when mouse is dragged
	 */
	public void mouseDragged() {
		
	}
	
	/**
	 * Executes when mouse is released
	 */
	public void mouseReleased() {
		
	}
	
	/**
	 * Executes when screen is switched to this screen
	 */
	public void switchedTo() {
		
	}
	
	
	
}
