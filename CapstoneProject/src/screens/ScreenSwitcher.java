package screens;

/**
 * Switches the screen
 */
public interface ScreenSwitcher {
	public static final int MENU_SCREEN = 0;
	public static final int FISHING_SCREEN = 1;
	public static final int SHOP_SCREEN = 2;
	public static final int INVENTORY_SCREEN = 3;
	public static final int AQUARIUM_SCREEN = 4;
	
	/**
	 * switches the screen
	 * @param i the constant for the screen to switch to
	 */
	public void switchScreen(int i);
}
