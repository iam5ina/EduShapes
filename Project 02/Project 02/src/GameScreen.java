import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import javax.swing.*;

/**
 * GameScreen is the main game panel for a shape recognition game.
 * It extends JPanel and displays a random shape to the user.
 * The player must identify the shape using either buttons or keyboard input.
 * The score increases with each correct answer and resets on an incorrect one.
 * High score is tracked and displayed.
 */
public class GameScreen extends JPanel {
    
    private final int width = 1000, height = 800;
    private final int x = 500, y = 100;
    private final JFrame frame;
    private Shape randomShape;
    private int score = 0;
    private int highScore = 0;
    private final int buttonWidth = 300,buttonHeight = 100;
    private final Font generalFont = new Font("SansSerif", Font.PLAIN, 28);
    
    // Swing components
    private final JButton a;
    private final JButton b;
    private final JButton c;
    private final JButton d;
    private final JButton exit;
    private final JLabel scoreL;
    private final JLabel highScoreL;
    // Listeners
    private final KeyboardTracker kl;
    private final ButtonListener bl;
    
    /**
     * Constructs the game screen, sets up the JFrame and adds components.
     */
    public GameScreen(){

        selectRandomShape();
        
        frame = new JFrame("Let's Play!");
        frame.setSize(width, height);
        kl = new KeyboardTracker();
        bl = new ButtonListener();
        
        
        this.setBackground(Color.WHITE);
        this.setPreferredSize(new Dimension(width,height));
        this.setLayout(null);

        // Exit Button
        exit = new JButton();
        exit.setForeground(Color.RED);
        exit.setFont(generalFont);
        exit.setText("EXIT!");
        exit.setBounds(20, 10, 150, 50);
        exit.addKeyListener(kl);
        exit.addActionListener(bl);
        this.add(exit);

        // Score Label
        scoreL = new JLabel();
        scoreL.setText("Score: " + score);
        scoreL.setFont(generalFont);
        scoreL.setForeground(Color.GREEN);
        scoreL.setBounds(800, 50, 150, 50);
        this.add(scoreL);

        // High Score Label
        highScoreL = new JLabel();
        highScoreL.setText("Highscore: " + highScore);
        highScoreL.setFont(generalFont);
        highScoreL.setForeground(Color.BLUE);
        highScoreL.setBounds(800, 100, 200, 50);
        highScoreL.setVisible(false);
        this.add(highScoreL);

        // Shape selection buttons
        a = new JButton();
        a.setText("1) Square");
        a.setFont(generalFont);
        a.setBounds(150, 500, buttonWidth, buttonHeight);
        a.addActionListener(bl);
        a.addKeyListener(kl);
        this.add(a);
        
        b = new JButton();
        b.setText("2) Diamond");
        b.setFont(generalFont);
        b.setBounds(150, 650, buttonWidth, buttonHeight);
        b.addActionListener(bl);
        b.addKeyListener(kl);
        this.add(b);

        c = new JButton();
        c.setText("3) Circle");
        c.setFont(generalFont);
        c.setBounds(550, 500, buttonWidth, buttonHeight);
        c.addActionListener(bl);
        c.addKeyListener(kl);
        this.add(c);

        d = new JButton();
        d.setText("4) Triangle");
        d.setFont(generalFont);
        d.setBounds(550, 650, buttonWidth, buttonHeight);
        d.addActionListener(bl);
        d.addKeyListener(kl);
        this.add(d);

        // Add panel to frame
        frame.add(this);
        frame.pack();
        frame.setLayout(null);
        frame.setVisible(true);
    }

    /**
     * Called automatically to repaint the panel.
     * Draws the current shape using its draw() method.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        randomShape.draw(g);
        
    }

    /**
     * Selects a new random shape from the four available types.
     */
    private void selectRandomShape() {
        Random r = new Random();
        switch (r.nextInt(4)) {
            case 0 -> randomShape = new Square(x, y);
            case 1 -> randomShape = new Diamond(x, y);
            case 2 -> randomShape = new Circle(x, y);
            case 3 -> randomShape = new Triangle(x, y);
        }
    }

    /**
     * Called when the user selects the correct shape.
     * Increases score and selects a new shape.
     */
    public void correctAnswer(){
        score ++;
        scoreL.setText("Score: " + score);
        selectRandomShape();
        repaint();
    }

    /**
     * Called when the user selects the wrong shape.
     * Updates high score if needed and resets score.
     */
    public void wrongAnswer(){
        if (highScore < score) highScore = score;
        if (!highScoreL.isVisible()){
                highScoreL.setVisible(true);
            }
        highScoreL.setText("Highscore: " + highScore);
        score = 0;
        scoreL.setText("Score: " + score);
        selectRandomShape();
        repaint();
    }

    /**
     * KeyboardTracker listens for key input (numbers 1-4 or ESC).
     * If correct key matches current shape, score increases. Otherwise, it resets.
     */
    public class KeyboardTracker implements KeyListener{

        @Override
        public void keyTyped(KeyEvent e) {}

        @Override
        public void keyPressed(KeyEvent e) {
            if (randomShape instanceof Square && e.getKeyCode()== KeyEvent.VK_1){
                correctAnswer();
            }else if (randomShape instanceof Diamond && e.getKeyCode()== KeyEvent.VK_2){
                correctAnswer();
            }else if (randomShape instanceof Circle && e.getKeyCode()== KeyEvent.VK_3){
                correctAnswer();
            }else if(randomShape instanceof Triangle && e.getKeyCode()== KeyEvent.VK_4){
                correctAnswer();
            }else if (e.getKeyCode()== KeyEvent.VK_ESCAPE) {
                System.exit(0);
            }else{
                wrongAnswer();
            }
        }

        @Override
        public void keyReleased(KeyEvent e) {}
        
    }

    /**
     * ButtonListener handles clicks on all shape buttons and the EXIT button.
     * If the clicked button matches the current shape, score increases. Otherwise, it resets.
     */
    public class ButtonListener implements ActionListener{

        @Override
        public void actionPerformed(ActionEvent e) {
            Object source = e.getSource();
            
            if  (source == c && randomShape instanceof Circle){
                correctAnswer();
            } else if  (source == d && randomShape instanceof Triangle){
                correctAnswer();
            } else if  (source == a && randomShape instanceof Square){
                correctAnswer();
            } else if  (source == b && randomShape instanceof Diamond){
                correctAnswer();
            }else if  (source == exit){
                System.exit(0);
            }else{
                wrongAnswer();
            }
        }   
    }

}