import java.awt.Color;
import java.awt.Image;
import java.util.ArrayList;
import java.util.List;
/**
 * Invader is the main enemy class
 */
public class Invader extends Ship {

	private static final float DROP_DISTANCE = 50;
	private int scoreValue;
	private List<Missile> alienBullets = new ArrayList<>();


	protected Invader(Panel panel, float x, float y, float width, float height, Image baseTexture, Image alternateTexture,
			String hitAudioPath, float moveSpeed, int health, int scoreValue) {
		super(panel, x, y, width, height, baseTexture, alternateTexture, hitAudioPath, moveSpeed, health);
		this.scoreValue = scoreValue;
		this.moveRight = true;
	}

	@Override
	/**
	 * Handles movement, shooting, and collision logic
	 */
	public void update() {
		if (moveLeft) x += moveSpeed;
		if (moveRight) x -= moveSpeed;
		if (shooting) shoot();
		if (collision) {
			decreaseHealth();
		}
		
		
		if (y + height >= (panel.PANEL_HEIGHT - Panel.PLAYER_HEIGHT - 30)) {
            panel.setGameOver(true);
            panel.setGameRunning(false);
        }

	}
	/**
	 * Method for moving the invader down once it hits a screen edge
	 */
	public void moveDown() {
		y += DROP_DISTANCE;
		moveLeft = !moveLeft;
		moveRight = !moveRight;
		moveSpeed *= 1.2;
	}
	/**
	 * Allows the invader to shoot
	 */
	public void shoot() {
	        panel.addAlienBullet(new Missile(panel, x, y, 10, 10, Color.YELLOW, false, 10));
	    }
	/**
	 * Allows the score value to be obtained
	 * @return the score value of this invader
	 */
	public int getScoreValue() {
		return scoreValue;
	}
	/**
	 * Get the alien bullets
	 * @return the alien bullets
	 */
	public List<Missile> getAlienBullets() {
		return alienBullets;
	}

	/**
	 * Set the alien bullets
	 * @param alienBullets -- the alien bullets
	 */
	public void setAlienBullets(List<Missile> alienBullets) {
		this.alienBullets = alienBullets;
	}

}
