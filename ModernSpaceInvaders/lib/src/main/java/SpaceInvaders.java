import java.awt.EventQueue;
import java.awt.event.*;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

/**
 * Initializer class
 */
@SuppressWarnings("serial")
public class SpaceInvaders extends JFrame{

	/**
	 * Initializes the game
	 */
	public SpaceInvaders()  {
        initUI();
    }
	
	


	private void initUI() {
//	    Panel panel = new Panel(this);
//	    add(panel);
	    setTitle("Space Invaders");
	    setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
	    
	    addWindowListener(new WindowAdapter() {
	    	@Override
	    	public void windowClosing(WindowEvent e) {
	    		int result = JOptionPane.showConfirmDialog(SpaceInvaders.this,
	    				"Are you sure you want to quit?",
	    				"Confirm Exit",
	    				JOptionPane.YES_NO_OPTION,
	    				JOptionPane.QUESTION_MESSAGE);
	    		
	    		if (result == JOptionPane.YES_NO_OPTION) {
	    			dispose();
	    		}
	    	}
	    });
	    
	    
	    setSize(900, 700); // YO CAN THIS SIZE CHANGE?
	    setLocationRelativeTo(null);
	    setResizable(false);
	    Panel panel = new Panel(this);
	    add(panel);
	    setVisible(true);

	    
	}


    /**
     * Starts the program
     * @param args-- args needed 4everymainfunct
     */
    public static void main(String[] args) {
        // Ensure UI updates are done on the Event Dispatch Thread
        EventQueue.invokeLater(() -> {
            SpaceInvaders ex = new SpaceInvaders();
            ex.setVisible(true);
        });
    }


}
