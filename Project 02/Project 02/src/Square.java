import java.awt.*;
/**
 * Represents a square shape drawn using fillRect.
 * The square is drawn with a random fill colored.
 */
public class Square extends Shape {
    private int x, y;
    private Color colour;

    // Constructs a square at the given x and y position.
    public Square(int x, int y){
        this.x = x;
        this.y = y;
        colour = new Color((int)(Math.random() * 0x1000000));

    }

    /**
     * Draws the square as a filled rectangle.
     */
    @Override
    void draw(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(colour);
        g2d.fillRect(x-100, y, 200, 200);
    }
    
}
