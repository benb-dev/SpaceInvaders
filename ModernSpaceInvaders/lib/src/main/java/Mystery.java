import java.awt.Image;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
/**
 * Mystery is a special invader that spawns going either left or right, and has a score value of 50, 100, 150, 300
 */
public class Mystery extends Ship {
	private final Map<String, Clip> audioClips = new HashMap<>();
	private int scoreValue;
	private Clip audioClip;
	/**
	 * Constructor for Mystery
	 * @param panel -- panel in which this object is part of
	 * @param x -- x position
	 * @param y -- y position
	 * @param width -- width of object
	 * @param height -- height of object
	 * @param baseTexture -- texture of object
	 * @param hitAudioPath -- hit audio path of object
	 * @param moveSpeed -- move speed of object
	 * @param health -- health of object
	 * @param scoreValue -- score value of object
	 */
	public Mystery(Panel panel, float x, float y, float width, float height, Image baseTexture,
			String hitAudioPath, float moveSpeed, int health, int scoreValue) {
		super(panel, x, y, width, height, baseTexture, hitAudioPath, moveSpeed, health);
		this.scoreValue = scoreValue;
		loadAudio("mysteryShip", "/sounds/aud_mystery.wav");
		
	}
	/**
	 * Sets the spawning direction to be left or right, 50/50 chance
	 */
	public void spawnDirection() {
		boolean goingRight = Math.random() < 0.5;
		if (goingRight) {
			this.moveRight = true;
			this.x = 0;
			this.y = 0;
		} else {
			this.moveLeft = true;
			this.x = panel.PANEL_WIDTH - 30;
			this.y = 0;
		}
	}
	/**
	 * Set the score value to be 50, 100, 150, or 300
	 */
	public void setScoreValue() {
		Random rand = new Random();
		int[] scores = {50, 100, 150, 300};
		int selectedScore = scores[rand.nextInt(scores.length)];
		this.scoreValue = selectedScore;
	}
	
	@Override
	/**
	 * Handles movement and collision logic, plays audio
	 */
	public void update() {
		if (moveLeft) x -= moveSpeed;
		if (moveRight) x += moveSpeed;
		if (collision) {
			decreaseHealth();
		}
		
		
		
		if (!isPlaying("mysteryShip")) {
	        play("mysteryShip");
	    }
	}
	
	/**
	 * Gets the score value for this object
	 * @return the score value of this object
	 */
	public int getScoreValue() {
		return scoreValue;
	}
	/**
	 * Gets the texture of the object
	 * @return the texture of the object
	 */
	public Image getTexture() {
		return baseTexture;
	}
	    
    /**
     * Artifact of the original purpose of this class
     * @param name of file to be played
     * @param path of file to be played
     */
    public void loadAudio(String name, String path) {
        try {
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(getClass().getResource(path));
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            audioClips.put(name, clip);
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }

    /**
     * Plays the sound given
     * @param name of the sound 
     */
    public void play(String name) {
        Clip clip = audioClips.get(name);
        if (clip != null) {
                clip.setFramePosition(0); 
                clip.start(); 
            }
        }
    /**
     * Checks to see if a sound is playing
     * @param name of the sound
     * @return true or false if the sound is playing
     */
    public boolean isPlaying(String name) {
        Clip clip = audioClips.get(name);
        return clip != null && clip.isRunning();
    }

	
	
}
