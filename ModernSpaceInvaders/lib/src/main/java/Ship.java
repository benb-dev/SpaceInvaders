import java.awt.Image;
import java.io.IOException;
import java.io.InputStream;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineEvent;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
/**
 * Superclass for all ship objects (player, invader, mystery)
 */
public abstract class Ship extends Drawable {
	
	protected Image hitTexture;
	protected boolean isHit = false;
	protected String hitAudioPath = "/sounds/hit.wav";
	protected boolean moveLeft;
	protected boolean moveRight;
	protected int health;
	protected float moveSpeed;
	protected boolean collision;
	protected boolean shooting;
	
	protected Ship(Panel panel, float x, float y, float width, float height, Image baseTexture, Image alternateTexture, String hitAudioPath, float moveSpeed, int health) {
		super(panel, x, y, width, height, baseTexture, alternateTexture);
		this.hitAudioPath = hitAudioPath;
		this.moveLeft = false;
		this.moveRight = false;
		this.moveSpeed = moveSpeed;
		this.health = health;
		this.shooting = false;
	}
	
	protected Ship(Panel panel, float x, float y, float width, float height, Image baseTexture, String hitAudioPath, float moveSpeed, int health) {
		super(panel, x, y, width, height, baseTexture);
		this.hitAudioPath = hitAudioPath;
		this.moveLeft = false;
		this.moveRight = false;
		this.moveSpeed = moveSpeed;
		this.health = health;
		this.shooting = false;
	}
	/**
	 * Get the hit texture
	 * @return the hit texture
	 */
	public Image getHitTexture() {
		return hitTexture;
	}
	/**
	 * Set the hit texture
	 * @param hitTexture to be set
	 */
	public void setHitTexture(Image hitTexture) {
		this.hitTexture = hitTexture;
	}
	/**
	 * Get the hit audio path
	 * @return the hit audio path
	 */
	public String getHitAudioPath() {
		return hitAudioPath;
	}
	/**
	 * Set the hit audio path
	 * @param hitAudioPath to be set
	 */
	public void setHitAudioPath(String hitAudioPath) {
		this.hitAudioPath = hitAudioPath;
	}
	/**
	 * Get the value of moving left
	 * @return the value of moving left
	 */
	public boolean isMoveLeft() {
		return moveLeft;
	}
	/**
	 * Set the value of moving left
	 * @param moveLeft to be true or false
	 */
	public void setMoveLeft(boolean moveLeft) {
		this.moveLeft = moveLeft;
	}
	/**
	 * Check to see if the ship is moving right
	 * @return value of moving right
	 */
	public boolean isMoveRight() {
		return moveRight;
	}
	/**
	 * Set the value of moving right
	 * @param moveRight to be true or false
	 */
	public void setMoveRight(boolean moveRight) {
		this.moveRight = moveRight;
	}
	/**
	 * Getter for the health
	 * @return the health of the ship
	 */
	public int getHealth() {
		return health;
	}
	/**
	 * Sets the health of the ship
	 * @param health of the ship to be set
	 */
	public void setHealth(int health) {
		this.health = health;
	}
	/**
	 * Gets the move speed of the ship
	 * @return the move speed of the ship
	 */
	public float getMoveSpeed() {
		return moveSpeed;
	}
	/**
	 * Set the move speed of the ship
	 * @param moveSpeed of the ship to be set
	 */
	public void setMoveSpeed(float moveSpeed) {
		this.moveSpeed = moveSpeed;
	}
	/**
	 * Checks if ship is hit
	 * @return true if the ship is hit
	 */
	public boolean isHit() {
		return isHit;
	}
	/**
	 * Set the hit value of the ship
	 * @param value to be set
	 */
	public void setHit(boolean value) {
		isHit = value;
	}
	/**
	 * Decrease the ship's health by one
	 */
	public void decreaseHealth() {
		health--;
	}
	
	/**
	 * Plays the given audio
	 * @param resourcePath -- the path of the audio to be played
	 */
    public void playSound(String resourcePath) {
        try {
            InputStream audioSrc = getClass().getResourceAsStream(resourcePath);
            if (audioSrc == null) {
                System.err.println("Audio resource not found: " + resourcePath);
                return;
            }

            InputStream bufferedIn = new java.io.BufferedInputStream(audioSrc);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(bufferedIn);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();

            clip.addLineListener(event -> {
                if (event.getType() == LineEvent.Type.STOP) {
                    clip.close();
                    try {
                        audioStream.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            });

        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }
}
