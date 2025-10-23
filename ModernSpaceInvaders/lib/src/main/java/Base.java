import java.awt.Color;
import java.awt.Image;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/**
 * Base is the player class, and it also handles key input logic
 */
public class Base extends Ship implements KeyListener {
	
	private static final long SHOT_COOLDOWN = 100;
	private String bulletSound = "/sounds/aud_basefire.wav";
	private long lastShotTime = 0;

	/**
	 * Constructor for the player
	 * @param panel -- the panel in which the player is a member of
	 * @param x -- the x position of the player
	 * @param y -- the y position of the player
	 * @param width -- the width of the player
	 * @param height -- the height of the player
	 * @param baseTexture -- the texture the player spawns with
	 * @param alternateTexture -- the texture the player gets after being hit
	 * @param hitAudioPath -- the path to the audio when the player is hit
	 * @param moveSpeed -- the move speed of the player
	 * @param health -- the health of the player
	 */
	public Base(Panel panel, float x, float y, float width, float height, Image baseTexture, Image alternateTexture, String hitAudioPath, int moveSpeed, int health) {
		super(panel, x, y, width, height, baseTexture, alternateTexture, hitAudioPath, moveSpeed, health);
	}
	
	@Override
	/**
	 * Handles moving and shooting logic
	 */
	public void update() {
		if (moveLeft && x >= 0) x -= moveSpeed;
		if (moveRight && x < panel.PANEL_WIDTH - width - 10) x += moveSpeed;
		if (shooting) shoot();
	}
	
	@Override
	/**
	 * Gets the current texture of the player
	 */
	public Image getCurrentTexture() {
        return isHit ? alternateTexture : baseTexture;
    }
	/**
	 * Allows the player to shoot by adding a bullet to the bullets list in Panel	
	 */
	public void shoot() {
		long currentTime = System.currentTimeMillis();
	    if (shooting && (currentTime - lastShotTime) > SHOT_COOLDOWN && panel.getBullets().size() < 25) {
	        panel.addBullet(new Missile(panel, x + width / 2 - 2 / 2, y - 10, 2, 10, Color.RED, true, 10));
	        lastShotTime = currentTime;
	        shooting = false;
	        playSound(bulletSound);
	    }
	}
	/**
	 * Setter method for shooting. Allows the player's shooting state to be set to true or false (like when pressing space)
	 * @param value -- truth value
	 */
	public void setIsShooting(boolean value) {
		this.shooting = value;
	}

	@Override
	/**
	 * Part of implementing KeyListener. Not used in this game
	 */
	public void keyTyped(KeyEvent e) {
		
	}

	@Override
	/**
	 * All key input is handled here
	 */
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        
//        if (key == KeyEvent.VK_P) {
//            panel.paused = !panel.paused;
//            panel.repaint(); 
//            return;
//        }
        
        if (panel.isGameRunning()) {
            if (key == KeyEvent.VK_LEFT) {
                moveLeft = true;
            }
            if (key == KeyEvent.VK_RIGHT) {
                moveRight = true;
            }
            if (key == KeyEvent.VK_SPACE) {                 
                setIsShooting(true);
            }

        } else { 
        	
             if (key == KeyEvent.VK_ENTER) {
                panel.resetGame();
            }
        }
   
         
    }


    @Override
    /**
     * Handles keys being released
     */
    public void keyReleased(KeyEvent e) {
         int key = e.getKeyCode();         

         if (key == KeyEvent.VK_LEFT) {
            moveLeft = false;
        }
        if (key == KeyEvent.VK_RIGHT) {
            moveRight = false;
        }
    }
	
}
