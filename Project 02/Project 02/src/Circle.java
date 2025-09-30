import java.awt.*;

    /**
     * Represents a circle shape drawn using fillOval.
     * The circle is drawn with a random fill color.
     */
public class Circle extends Shape {
    private int x, y;
    private Color colour;

    // Constructs a circle centered at the given x and y position.
    public Circle(int x, int y){
        this.x = x;
        this.y = y;
        colour = new Color((int)(Math.random() * 0x1000000));

    }


    /**
     * Draws the circle using a filled oval.
     */
    @Override
    void draw(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(colour);
        g2d.fillOval(x-100, y, 200, 200);    
    }
    
}
