import java.awt.*;
import javax.swing.ImageIcon;

/**
 * Simple class for modeling the hit marker texture that appears when invaders are destroyed
 */
public class HitMarker {
	
	private float x, y;
	private Image texture;
	private int framecount;
	
	/**
	 * Constructor for hitMarker that takes in x, y, image
	 * @param x -- x position
	 * @param y -- y position
	 * @param img -- texture for the hit marker
	 */
	public HitMarker(float x, float y, String img) {
		this.x = x;
		this.y = y;
		this.texture = new ImageIcon(img).getImage();
		this.framecount = 2;
	}
	
	/**
	 * Responsible for the duration of the hit marker being on screen
	 */
	public void update() {
		framecount--;
	}
	/**
	 * Checks to see if hit marker is still active
	 * @return the state of the hit marker being active
	 */
	public boolean isAlive() {
		return framecount > 0;
	}
	/**
	 * Draws the hit marker
	 * @param m2d -- Graphics2D object
	 */
	public void drawParticle(Graphics2D m2d) {
		m2d.drawImage(texture, (int) x, (int) y, null);
	}

}
