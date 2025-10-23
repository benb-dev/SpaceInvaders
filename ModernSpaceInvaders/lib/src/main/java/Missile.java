import java.awt.Color;
/**
 * Missile is the main projectile in the game 
 */
public class Missile extends Drawable {
	private boolean moveUp;
	private double velocity;
//    private BufferedImage spriteSheet;
//    public static BufferedImage currentFrame;
//    public static BufferedImage scaledFrame = scaleImage(currentFrame, 4);
//
//    int frameWidth = 32;
//    int frameHeight = 32;
//
//    // Define which frame to extract (col = 1, row = 0)
//    int col = 1;
//    int row = 0;

    protected Missile(Panel panel, float x, float y, float width, float height, Color color, boolean moveUp, double velocity) {
        super(panel, x, y, width, height, color);
        this.moveUp = moveUp;
        this.velocity = velocity;
    }

    /**
     * Updates the position of the missile
     */
    @Override
    public void update() {
        if (moveUp) {
        	y -= velocity;
        } else {
        	y += velocity;
        }
    }

    /** Checks to see if the missile is intersecting a ship
     * @param object--Ship object
     * @return boolean corresponding to if the missile is intersecting a ship
     */
    public boolean intersects(Ship object) {
        return this.getBounds().intersects(object.getBounds());
    }
    

}