import java.awt.Image;
import java.util.HashMap;
import java.util.Map;
import javax.swing.ImageIcon;
/**
 * TextureManager handles all textures in a list of loaded textures
 */
public class TextureManager {

    private static TextureManager instance;

    private Map<String, Image> textures;

    private TextureManager() {
        textures = new HashMap<>();
        preloadTextures();
    }
    /**
     * Due to the Singleton design, getInstance returns the one any only instance of TextureManager
     * @return the only instance of TextureManager
     */
    public static TextureManager getInstance() {
        if (instance == null) {
            instance = new TextureManager();
        }
        return instance;
    }

    private void preloadTextures() {
        textures.put("invaderTopA", new ImageIcon(getClass().getResource("/img_invadertopA.png")).getImage());
        textures.put("invaderTopB", new ImageIcon(getClass().getResource("/img_invadertopB.png")).getImage());
        textures.put("invaderMiddleA", new ImageIcon(getClass().getResource("/img_invadermiddleA.png")).getImage());
        textures.put("invaderMiddleB", new ImageIcon(getClass().getResource("/img_invadermiddleB.png")).getImage());
        textures.put("invaderBottomA", new ImageIcon(getClass().getResource("/img_invaderbottomA.png")).getImage());
        textures.put("invaderBottomB", new ImageIcon(getClass().getResource("/img_invaderbottomB.png")).getImage());
        textures.put("mystery", new ImageIcon(getClass().getResource("/mystery.png")).getImage());
        textures.put("base", new ImageIcon(getClass().getResource("/mainShip.png")).getImage());
        textures.put("baseHit", new ImageIcon(getClass().getResource("/mainShipVeryDamaged.png")).getImage());
        textures.put("hitmarker", new ImageIcon(getClass().getResource("/img_invaderhit.png")).getImage());
    }
    /**
     * Used to get any texture
     * @param id -- the name of the texture
     * @return the Image pertaining to the name of the texture
     */
    public Image getTexture(String id) {
        return textures.get(id);
    }
}