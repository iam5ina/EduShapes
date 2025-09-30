public class Project2Runner {
    
    /*
     * Name: Seyed Sina Kazemeini
     * Student ID: 501068655
     * 
     ******** Project Description ********
     * Shape Guessing Game
     * 
     * This program is a simple interactive shape recognition game using Java Swing and 2D graphics.
     * At each round, a random shape (Square, Circle, Triangle, or Diamond) is displayed on the screen.
     * The player must guess the shape by either:
     *  - Clicking the correct labeled button (ActionListener), or
     *  - Pressing the correct number key (1-4) on the keyboard (KeyListener).
     * 
     * Each correct answer increases the score. A wrong answer resets the score and updates the high score if needed.
     * An "EXIT!" button (and ESC key) allows quitting the game.
     * 
     ******** Swing Requirement ********
     * 
     * My program satisfies the Swing requirement by using multiple unique Swing components.
     * In the `GameScreen.java` file, starting from line 53, I define and use:
     * - Five `JButton` components (`a`(line 81), `b`(line 89), `c`(line 97), `d`(line 105), and `exit`(line 54)) for shape selection and quitting the game.
     * - Two `JLabel` components (`scoreL`(line 64) and `highScoreL`(line 72)) to display the current score and high score.
     * - These components are initialized in the constructor of `GameScreen` and added to the JPanel.
     * Together, these provide the user with interactivity and visual feedback.
     * 
     ******** 2D Graphics Requirement ********
     *
     * My program satisfies the 2D graphics requirement by creating a custom `JPanel` for drawing.
     * This panel is implemented in the `GameScreen` class, which extends `JPanel`.
     * I override the `paintComponent` method (line 124) to draw one of four custom shape objects,
     * which are subclasses of an abstract class `Shape` (`Shape.java`). These shape classes — `Square`, `Circle`, `Diamond`, and `Triangle` —
     * each implement their own `draw(Graphics g)` method using 2D drawing operations like `fillRect`, `fillOval`, and `fillPolygon`.
     *
     ******** Event Listener Requirement ********
     *
     * My program satisfies the event listener requirement by including both an `ActionListener` and a `KeyListener`.
     * The `ButtonListener` class (line 206) implements `ActionListener` and handles button presses
     * to determine if the user's guess was correct or not. The `KeyboardTracker` class (line 175)
     * implements `KeyListener` and listens for number key presses (1-4) and ESC to provide an alternate way to interact with the game.
     * These listeners are attached to all buttons (starting from line 54) to ensure keyboard interaction is always active.
     */


    public static void main(String[] args) {
        GameScreen gs = new GameScreen();
    }
}
