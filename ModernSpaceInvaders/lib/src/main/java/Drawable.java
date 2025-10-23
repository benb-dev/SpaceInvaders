import java.awt.Color;
import java.awt.Image;
import java.awt.Shape;
import java.awt.geom.Rectangle2D;
/**
 * Drawable is the superclass for most objects in this game
 */
public abstract class Drawable {
	protected float x;
	protected float y;
	protected float width; 
	protected float height;
	protected boolean toggleTexture;
	protected Image baseTexture;
	protected Image alternateTexture;
	protected Color color;
	private Rectangle2D shape;
	protected Panel panel;
	/**
	 * Checks to see if the texture has been set to the alternate texture
	 * @return the state of the toggle texture
	 */
	public boolean isToggleTexture() {
		return toggleTexture;
	}
	/**
	 * All drawable objects need to implement their version of update
	 */
	public abstract void update();
	
	// For objects who have multiple textures
	protected Drawable(Panel panel, float x, float y, float width, float height, Image baseTexture, Image alternateTexture) {
		this.x = x;
		this.y = y;
		this.width = width;
		this.height = height;
		this.baseTexture = baseTexture;
		this.alternateTexture = alternateTexture;
		this.panel = panel;
		shape = new Rectangle2D.Float(x, y, width, height);
	}
	
	// For objects with only one texture
	protected Drawable(Panel panel, float x, float y, float width, float height, Image baseTexture) {
		this.x = x;
		this.y = y;
		this.width = width;
		this.height = height;
		this.baseTexture = baseTexture;
		this.panel = panel;
		shape = new Rectangle2D.Float(x, y, width, height);
	}
	// For objects who have no texture
	protected Drawable(Panel panel, float x, float y, float width, float height, Color color) {
		this.x = x;
		this.y = y;
		this.width = width;
		this.height = height;
		this.color = color;
		this.panel = panel;
		shape = new Rectangle2D.Float(x, y, width, height);
	}
		
	/** Returns shape of object
	 * @return shape of the object
	 */
	public Shape getShape() {
        return shape;
    }
	
	/** Returns color of object
	 * @return color of the object
	 */
	public Color getColor() {
        return color;
    }
	
	/**
	 * Updates the texture (used in animating alien textures)
	 */
	public void updateTexture() {
        toggleTexture = !toggleTexture;
    }
	
	/** Gets the current texture
	 * @return current texture of the object
	 */
	public Image getCurrentTexture() {
        return toggleTexture ? baseTexture : alternateTexture;
    }
    
	/** Gets the bounding box for the object
	 * @return bounds of the current object (for collision checking)
	 */
	public Rectangle2D.Float getBounds() {
	    return new Rectangle2D.Float(x, y, width, height);
	}
	
	/** Gets the x value of the object
	 * @return x value of the object
	 */
	public float getX() {
		return x;
	}
	
	/** Gets the y value of the object
	 * @return y value of the object
	 */
	public float getY() {
		return y;
	}
	
	/** Gets the width of the object
	 * @return width of the object
	 */
	public float getWidth() {
		return width;
	}
	
	/** Gets the height of the object
	 * @return height of the object
	 */
	public float getHeight() {
		return height;
	}
}
