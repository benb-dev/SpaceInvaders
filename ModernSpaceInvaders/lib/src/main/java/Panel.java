import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Random;
import java.util.Set;

import javax.swing.*;

/**
 * Panel for the game. Basically does everything :D
 */
@SuppressWarnings("serial")
public class Panel extends JPanel implements ActionListener, KeyListener {
		
		/**
		 * The panel width
		 */
        final int PANEL_WIDTH = 900;
        /**
         * The panel height
         */
        final int PANEL_HEIGHT = 700;
        /**
         * Player width
         */
        public static final float PLAYER_WIDTH = 40;
        /**
         * Player height
         */
        public static final float PLAYER_HEIGHT = 20;
        private final int BULLET_SPEED = 10;
        private final int ALIEN_ROWS = 5;
        private final int ALIEN_COLS = 10;
        private final int ALIEN_H_SPACING = 15;
        private final int ALIEN_V_SPACING = 10;
        private final int ALIEN_START_Y = 50;
        private final int ALIEN_WIDTH = 30;
        private final int ALIEN_HEIGHT = 24;
        private boolean mysterySpawned;
        private Image backgroundImage = new ImageIcon("src/main/resources/bg_1_1.png").getImage();

        private boolean paused;
        private Timer timer;
        private long frameCount = 0;
        
        /**
    	 * Variable for if the game is running
    	 */
    	private boolean gameRunning = false;
    	/**
    	 * Variable for if the game is over
    	 */
    	private boolean gameOver = false;
    	/**
    	 * Variable for if the game is run
    	 */
    	private boolean gameWon = false;



        private Base player;
        private List<Invader> aliens;
        private List<Mystery> mysteryEnemies;
        /**
    	 * List containing all current bullet objects
    	 */
    	private List<Missile> bullets;
    	/**
    	 * Allow other classes to add bullets
    	 * @param missile -- bullet to be added
    	 */
    	public void addBullet(Missile missile) {
    		bullets.add(missile);
    	}
    	/**
    	 * List containing all current alien bullet objects
    	 */
    	private List<Missile> alienBullets;
    	/**
    	 * Allow other classes to add alien bullets
    	 * @param missile -- alien bullet to be added
    	 */
    	public void addAlienBullet(Missile missile) {
    		alienBullets.add(missile);
    	}
    	Random rand = new Random();
    	TextureManager textureManager = TextureManager.getInstance();

        private int score = 0;
        String hitAudioPath = "/sounds/aud_hit.wav";

        
        private JMenuItem newGameItem;
        private JMenuItem pauseItem;
        private JMenuItem resumeItem;
        private JMenuItem quitItem;
        private JMenuItem aboutItem;
        
        private List<HitMarker> hitMarkers = new ArrayList<>();
        
        private StateOfGame state;
     
        private final JFrame frame;

        /**
         * Constructs the initial panel
         * @param frame -- frame to add to
         */
        public Panel(JFrame frame) {
            this.frame = frame;
            state = StateOfGame.START;
            JMenuBar menu = createMenu();
            frame.setJMenuBar(menu);
            initGamePanel();
            updateMenuState();
        }
        
        /**
         * Creates the JMenuBar
         * @return menu bar
         */
        public JMenuBar createMenu() {
      	  JMenuBar menuBar = new JMenuBar();
            
            JMenu gameMenu = new JMenu("Game");
            newGameItem = new JMenuItem("New Game");
            pauseItem = new JMenuItem("Pause");
            resumeItem = new JMenuItem("Resume");
            quitItem = new JMenuItem("Quit");
            
            gameMenu.add(newGameItem);
            gameMenu.addSeparator();
            gameMenu.add(pauseItem);
            gameMenu.add(resumeItem);
            gameMenu.addSeparator();
            gameMenu.add(quitItem);
            
            JMenu helpMenu = new JMenu("Help");
            aboutItem = new JMenuItem("About...");
            JMenuItem instructionsItem = new JMenuItem("Game Instructions");
            helpMenu.add(aboutItem);
            helpMenu.addSeparator();
            helpMenu.add(instructionsItem);
            
            menuBar.add(gameMenu);
            menuBar.add(helpMenu);
            
            newGameItem.addActionListener(e -> {
            	int confirm = JOptionPane.showConfirmDialog(
            			frame,
            			"Are you sure you want to start a new Invasion?",
            			"Start New Invasion",
            			JOptionPane.YES_NO_OPTION,
            			JOptionPane.QUESTION_MESSAGE);
            	if (confirm == JOptionPane.YES_OPTION) {
            		startGame();
            	}
            });
            
            pauseItem.addActionListener(e -> pauseGame());

            resumeItem.addActionListener(e -> resumeGame());
            
            quitItem.addActionListener(e -> {
            	int confirmMenu = JOptionPane.showConfirmDialog(
            			frame,
            			"Are you sure you want to quit Space Invaders?",
            			"Confirm Exit",
            			JOptionPane.YES_NO_OPTION,
            			JOptionPane.QUESTION_MESSAGE);
            	
            			if (confirmMenu == JOptionPane.YES_OPTION) {
            				frame.dispose();
            			}
            			});
            
            aboutItem.addActionListener(e -> JOptionPane.showMessageDialog(frame,
                    "----------------------------\nSpace Invaders!\nBy Isaiah and Ben\n----------------------------",
                    "About",
                    JOptionPane.INFORMATION_MESSAGE));
            
            instructionsItem.addActionListener(e -> JOptionPane.showMessageDialog(frame,
                    "Click 'Game' -> 'New Game' to start a new Invasion!",
                    "About",
                    JOptionPane.INFORMATION_MESSAGE));
            
            //updateMenuState();
            frame.setJMenuBar(menuBar);
            
            return menuBar;
      }
        
        private void updateMenuState() {
        	switch (state) {
        	case START:
        		newGameItem.setEnabled(true);
        		pauseItem.setEnabled(false);
        		resumeItem.setEnabled(false);
        		break;
        	case RUNNING:
        		newGameItem.setEnabled(true);
        		pauseItem.setEnabled(true);
        		resumeItem.setEnabled(false);
        		break;
        	case PAUSED:
        		newGameItem.setEnabled(true);
        		pauseItem.setEnabled(false);
        		resumeItem.setEnabled(true);
        		break;
		
        }
     }
        
        private void startGame() {        	
        	resetGame();
        	timer.start();
        	repaint();
        	gameRunning = true;
        	updateMenuState();

        }
        
        private void pauseGame() {
        	if (state == StateOfGame.RUNNING) {
        		state = StateOfGame.PAUSED;
        		timer.stop();
            	updateMenuState();
        		//repaint();
        		gameRunning = true;
        		paused = true;
            	updateMenuState();
            	repaint();


        		
        	}
        	
        }
        
        private void resumeGame() {
        	if (state == StateOfGame.PAUSED) {
        		state = StateOfGame.RUNNING;
        		repaint();
        		//gameRunning = true;
        		paused = false;
        		timer.start();
            	updateMenuState();



        	}
        }
        
        /**
    	 * Resets the game to default values
    	 */
        public void resetGame() {
        	player = new Base(this, (PANEL_WIDTH - PLAYER_WIDTH) / 2, PANEL_HEIGHT - PLAYER_HEIGHT - 60, PLAYER_WIDTH,
    				PLAYER_HEIGHT, textureManager.getTexture("base"), textureManager.getTexture("baseHit"), hitAudioPath, 8,
    				2);
    		addKeyListener(player);
    		aliens = new ArrayList<>();
    		bullets = new ArrayList<>();
    		alienBullets = new ArrayList<>();
    		mysteryEnemies = new ArrayList<>();
    		mysterySpawned = false;

    		// Spawn the invaders
    		for (int row = 0; row < ALIEN_ROWS; row++) {
    			for (int col = 0; col < ALIEN_COLS; col++) {
    				int x = col * (ALIEN_WIDTH + ALIEN_H_SPACING) + ALIEN_H_SPACING + 215;
    				int y = row * (ALIEN_HEIGHT + ALIEN_V_SPACING) + ALIEN_START_Y;
    				if (row == 0) {
    					aliens.add(new Invader(this, x, y, 24, 30, textureManager.getTexture("invaderTopA"),
    							textureManager.getTexture("invaderTopB"), hitAudioPath, 2, 1, 30));
    				} else if (row == 1 || row == 2) {
    					aliens.add(new Invader(this, x, y, 24, 30, textureManager.getTexture("invaderMiddleA"),
    							textureManager.getTexture("invaderMiddleB"), hitAudioPath, 2, 1, 20));
    				} else if (row == 3 || row == 4) {
    					aliens.add(new Invader(this, x, y, 24, 30, textureManager.getTexture("invaderBottomA"),
    							textureManager.getTexture("invaderBottomB"), hitAudioPath, 2, 1, 10));
    				}
    			}
    		}

    		score = 0;
    		frameCount = 0;
    		player.setIsShooting(false);
    		gameRunning = true;
    		gameOver = false;
    		gameWon = false;
    		timer.start();
    		requestFocusInWindow();
            state = StateOfGame.RUNNING;
            paused = false;
            updateMenuState();


        }


        private void initGamePanel() {
            setBackground(Color.BLACK);
            setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
            setFocusable(true);
            addKeyListener(this);
            timer = new Timer(16, this); // ~60 FPS


        }

        /**
         * Constructs the initial panel
         */
        public Panel() {
        	JMenuBar menu = createMenu();
        	this.frame = new JFrame();
        	frame.setJMenuBar(menu);
            initGamePanel();
            resetGame();
            updateMenuState();
        }



        

        /**
         * Overridden version of actionPerformed to update the game and draw the screen
         */
        @Override
        public void actionPerformed(ActionEvent e) {
            if (gameRunning && !paused) {
                updateGame();
                repaint(); 
            } else if (gameRunning && paused){
            	repaint();
            } else {
                timer.stop();
                repaint();
            }
        }


        private void updateGame() {
    		frameCount++;
    		boolean moveDown = false;
    		for (Invader alien : aliens) {
    			if (alien.getX() <= 0 || alien.getX() >= PANEL_WIDTH - alien.getWidth() - 20) {
    				moveDown = true;
    				break;
    			}
    		}

    		if (moveDown) {
    			for (Invader alien : aliens) {
    				alien.moveDown();
    			}
    		}

    		List<List<? extends Ship>> allGameObjects = List.of(aliens, mysteryEnemies, List.of(player));

    		for (List<? extends Ship> group : allGameObjects) {
    			for (Ship obj : group) {
    				obj.update();
    			}
    		}

    		// Bullet Movement and Removal
    		ListIterator<Missile> bulletIterator = bullets.listIterator();
    		while (bulletIterator.hasNext()) {
    			Missile bullet = bulletIterator.next();
    			float x = bullet.getX();
    			float y = bullet.getY() - BULLET_SPEED;
    			float width = bullet.getWidth();
    			float height = bullet.getHeight();
    			Color bulletColor = bullet.getColor();

    			if (y + height < 0 || y + height > PANEL_HEIGHT) {
    				bulletIterator.remove();
    			} else {
    				bulletIterator.set(new Missile(this, x, y, width, height, bulletColor, true, 10));
    			}
    		}

    		// Update alien textures
    		if (frameCount % 10 == 0) {
    			for (Invader alien : aliens) {
    				alien.updateTexture();
    			}
    		}

    		if (!mysterySpawned) {

    			float chance = rand.nextFloat();
    			if (chance < 0.003f) {
    				mysterySpawned = true;
    				System.out.println(mysterySpawned);
    				var mystery = new Mystery(this, PANEL_WIDTH / 2, 0, 24, 30, textureManager.getTexture("mystery"),
    						hitAudioPath, 4, 1, 0);
    				System.out.println("spawned mystery!");
    				mystery.spawnDirection();
    				mystery.setScoreValue();
    				mysteryEnemies.add(mystery);
    			}
    		}

    		// Collision Detection: Bullets vs Aliens
    		Iterator<Invader> alienIterator = aliens.iterator();
    		while (alienIterator.hasNext()) {
    			Invader alien = alienIterator.next();
    			List<Missile> bulletsSnapshot = new ArrayList<>(bullets);
    			for (Missile bullet : bulletsSnapshot) {
    				if (bullet.intersects(alien)) {
    					alien.playSound(hitAudioPath);
    					bullets.remove(bullet);
    					alien.decreaseHealth();
    					if (alien.getHealth() == 0) {
    						hitMarkers.add(
    								new HitMarker(alien.getX(), alien.getY(), "src/main/resources/img_invaderhit.png"));
    						alienIterator.remove();
    						score += alien.getScoreValue();
    						break;
    					}
    				}
    			}
    		}

    		// Collision Detection: Bullets vs Mystery
    		Iterator<Mystery> mysteryIterator = mysteryEnemies.iterator();
    		while (mysteryIterator.hasNext()) {
    			Mystery mystery = mysteryIterator.next();
    			// -20 and 20 allow for the mystery enemy to spawn offscreen
    			if (mystery.x < -20 || mystery.x + mystery.width >= PANEL_WIDTH + 20) {
    				mysteryIterator.remove();
    			}

    			List<Missile> bulletsSnapshot = new ArrayList<>(bullets);
    			for (Missile bullet : bulletsSnapshot) {
    				if (bullet.intersects(mystery)) {
    					mystery.playSound(hitAudioPath);
    					bullets.remove(bullet);
    					mystery.decreaseHealth();
    					if (mystery.getHealth() == 0) {
    						mysteryIterator.remove();
    						score += mystery.getScoreValue();
    						break;
    					}
    				}
    			}
    		}

    		// Collision Detection: Bullets vs Player
    		List<Missile> bulletsSnapshot = new ArrayList<>(alienBullets);
    		boolean wasHit = false;

    		for (Missile bullet : bulletsSnapshot) {
    			if (bullet.intersects(player)) {
    				player.playSound(hitAudioPath);
    				player.setHit(true);
    				alienBullets.remove(bullet);
    				wasHit = true;
    				break;
    			}
    		}

    		// Alien shooting
    		if (frameCount % 100 == 0) {
    			double mean = aliens.size() / 4.0;
    			double stdDev = 3.0;
    			int numAliensToShoot = Math.min(5, aliens.size());

    			Set<Integer> gaussianDist = new LinkedHashSet<>();
    			while (gaussianDist.size() < numAliensToShoot) {
    				int value = (int) Math.round(mean + stdDev * rand.nextGaussian());

    				if (value >= 0 && value < aliens.size()) {
    					gaussianDist.add(value);
    				}
    			}

    			for (int i : gaussianDist) {
    				aliens.get(i).shoot();
//    				System.out.println("alien size: " + aliens.size());
//    				System.out.println("mean: " + mean);
//    				System.out.println("Random aliens to fire: " + gaussianDist);
    			}

    		}

    		// Alien missile traversal
    		ListIterator<Missile> alienBulletIterator = alienBullets.listIterator();
    		while (alienBulletIterator.hasNext()) {
    			Missile bullet = alienBulletIterator.next();
    			float x = bullet.getX();
    			float y = bullet.getY() + BULLET_SPEED;
    			float width = bullet.getWidth();
    			float height = bullet.getHeight();
    			Color bulletColor = bullet.getColor();

    			if (y + height < 0 || y + height > PANEL_HEIGHT) {
    				alienBulletIterator.remove();
    			} else {
    				alienBulletIterator.set(new Missile(this, x, y, width, height, bulletColor, false, 10));
    			}
    		}

    		Iterator<HitMarker> particleIterator = hitMarkers.iterator();
    		while (particleIterator.hasNext()) {
    			HitMarker mark = particleIterator.next();
    			mark.update();
    			if (!mark.isAlive()) {
    				particleIterator.remove();
    			}
    		}

    		if (wasHit) {
    			player.decreaseHealth();
    		}

    		// Check for Win Condition
    		if (aliens.isEmpty()) {
    			gameWon = true;
    			gameRunning = false;
    		}

    		if (player.getHealth() == 0) {
    			gameOver = true;
    			gameRunning = false;
    		}

    	}



        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            
            
          
            
       	 Graphics2D g2d = (Graphics2D) g;
       	 
 

            if (state == StateOfGame.PAUSED) {
            	g2d.setColor(new Color(0, 0, 0, 150));
            	g2d.fillRect(0, 0, getWidth(), getHeight());
            	drawPaused(g2d);
            	
            }
            else {
            

                 g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                 
                 
                 g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);


                 if (gameRunning) {
                     drawGameObjects(g2d);
                 } else if (gameOver) {
                     drawGameOver(g2d);
                 } else if (gameWon) {
                     drawGameWon(g2d);
                 } 
                
                 if (paused) {
                 	g2d.setColor(new Color(0, 0, 0, 150)); // semi-transparent overlay
                     g2d.fillRect(0, 0, PANEL_WIDTH, PANEL_HEIGHT);
                     drawPaused(g2d);
                 }

                 drawScore(g2d);


            }
            
           
        }


        private void drawGameObjects(Graphics2D g2d) {
    		// Draw Player
    		Image playerTexture = player.getCurrentTexture();
    		g2d.drawImage(playerTexture, (int) player.getX(), (int) player.getY(), (int) player.getWidth(),
    				(int) player.getHeight(), this);

    		for (HitMarker mark : hitMarkers) {
    			mark.drawParticle(g2d);
    		}

    		// Draw Aliens
    		for (Invader alien : aliens) {
    			Image alienTexture = alien.getCurrentTexture();
    			g2d.drawImage(alienTexture, (int) alien.getX(), (int) alien.getY(), ALIEN_WIDTH, ALIEN_HEIGHT,
    					this);
    		}
    		// Draw mystery enemies
    		for (Mystery mystery : mysteryEnemies) {
    			Image texture = mystery.getTexture();
    			g2d.drawImage(texture, (int) mystery.getX(), (int) mystery.getY(), ALIEN_WIDTH, ALIEN_HEIGHT,
    					this);
    		}
    		// Draw bullets
    		for (Missile bullet : bullets) {
    			g2d.setColor(bullet.getColor());
    			g2d.fill(bullet.getShape());
    		}
    		// Draw enemy bullets
    		for (Missile alienBullet : alienBullets) {
    			g2d.setColor(alienBullet.getColor());
    			g2d.fill(alienBullet.getShape());
    		}

    	}



        private void drawScore(Graphics2D g2d) {
            g2d.setColor(Color.GREEN);
            g2d.setFont(new Font("Arial", Font.BOLD, 16));
            g2d.drawString("Score: " + score, 10, 20);
        }


        private void drawGameOver(Graphics2D g2d) {
            String msg = "Game Over";
            String restartMsg = "Click 'New Game' to Restart";
            Font largeFont = new Font("Arial", Font.BOLD, 48);
            Font smallFont = new Font("Arial", Font.BOLD, 24);
            FontMetrics fmLarge = getFontMetrics(largeFont);
            FontMetrics fmSmall = getFontMetrics(smallFont);


            g2d.setColor(Color.RED);
            g2d.setFont(largeFont);
            g2d.drawString(msg, (PANEL_WIDTH - fmLarge.stringWidth(msg)) / 2, PANEL_HEIGHT / 2 - 20);


            g2d.setColor(Color.WHITE);
            g2d.setFont(smallFont);
            g2d.drawString(restartMsg, (PANEL_WIDTH - fmSmall.stringWidth(restartMsg)) / 2, PANEL_HEIGHT / 2 + 30);


            String finalScoreMsg = "Final Score: " + score;
            FontMetrics fmScore = getFontMetrics(smallFont); // Reuse small font metrics
            g2d.drawString(finalScoreMsg, (PANEL_WIDTH - fmScore.stringWidth(finalScoreMsg)) / 2, PANEL_HEIGHT / 2 + 70);
        }


         private void drawGameWon(Graphics2D g2d) {
            String msg = "You Win!";
            String restartMsg = "Press Enter to Play Again";
            Font largeFont = new Font("Arial", Font.BOLD, 48);
            Font smallFont = new Font("Arial", Font.BOLD, 24);
            FontMetrics fmLarge = getFontMetrics(largeFont);
            FontMetrics fmSmall = getFontMetrics(smallFont);


            g2d.setColor(Color.GREEN);
            g2d.setFont(largeFont);
            g2d.drawString(msg, (PANEL_WIDTH - fmLarge.stringWidth(msg)) / 2, PANEL_HEIGHT / 2 - 20);


            g2d.setColor(Color.WHITE);
            g2d.setFont(smallFont);
            g2d.drawString(restartMsg, (PANEL_WIDTH - fmSmall.stringWidth(restartMsg)) / 2, PANEL_HEIGHT / 2 + 30);


            String finalScoreMsg = "Final Score: " + score;
            FontMetrics fmScore = getFontMetrics(smallFont); 
            g2d.drawString(finalScoreMsg, (PANEL_WIDTH - fmScore.stringWidth(finalScoreMsg)) / 2, PANEL_HEIGHT / 2 + 70);
        }

         private void drawPaused(Graphics2D g2d) {
		    g2d.setColor(Color.YELLOW);
		    g2d.setFont(new Font("Arial", Font.BOLD, 36));
		    String pauseMsg = "Game Paused";
		    FontMetrics fm = getFontMetrics(g2d.getFont());
		    g2d.drawString(pauseMsg, (PANEL_WIDTH - fm.stringWidth(pauseMsg)) / 2, PANEL_HEIGHT / 2);
         }


         @Override
     	/**
     	 * Not used here in panel, but necessary as a part of implementing KeyListener. Key inputs are handled in Base, however, the KeyListeners are added here in Panel.
     	 */
     	public void keyTyped(KeyEvent e) {

     	}

     	@Override
     	/**
     	 * Not used here in panel, but necessary as a part of implementing KeyListener. Key inputs are handled in Base, however, the KeyListeners are added here in Panel.
     	 */
     	public void keyPressed(KeyEvent e) {

     	}

     	@Override
     	/**
     	 * Not used here in panel, but necessary as a part of implementing KeyListener. Key inputs are handled in Base, however, the KeyListeners are added here in Panel.
     	 */
     	public void keyReleased(KeyEvent e) {

     	}

     	/**
     	 * Sets the game state 
     	 * @param gameRunning -- game running
     	 */
		public void setGameRunning(boolean gameRunning) {
			this.gameRunning = gameRunning;
		}
		
		/**
		 * Sets the game state
		 * @param gameOver -- game over state
		 */
		public void setGameOver(boolean gameOver) {
			this.gameOver = gameOver;
		}
		
		/**
		 * Sets the game state
		 * @param gameWon -- game won
		 */
		public void setGameWon(boolean gameWon) {
			this.gameWon = gameWon;
		}

		
		/**
		 * Checking game state
		 * @return the state of game running
		 */
		public boolean isGameRunning() {
			return gameRunning;
		}

		/**
		 * Checking the game over
		 * @return the state of the game over
		 */
		public boolean isGameOver() {
			return gameOver;
		}

		/**
		 * Checking the game won
		 * @return the state of the game won
		 */
		public boolean isGameWon() {
			return gameWon;
		}
		/**
		 * Get the bullets
		 * @return the bullets
		 */
		public List<Missile> getBullets() {
			return bullets;
		}
		/**
		 * Get the alien bullets
		 * @return the alien bullets
		 */
		public List<Missile> getAlienBullets() {
			return alienBullets;
		}
     }

