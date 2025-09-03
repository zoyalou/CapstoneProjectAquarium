package core;

import processing.core.PApplet;

/**
This class is the Main file and controls all of the other classes. 
@author Rishika
@version 5-4-2025
*/
public class Main {
	
	/**
	 * This method runs the entire program. 
	 */
	public static void main(String[] args) {
		DrawingSurface drawing = new DrawingSurface();
		PApplet.runSketch(new String[]{""}, drawing);
		drawing.windowResizable(true);
	}

}
