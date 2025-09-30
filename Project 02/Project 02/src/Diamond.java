import java.awt.*;

/**
 * Represents a diamond shape drawn using fillPolygon.
 * The diamond is constructed with 4 points and a random color.
 */

public class Diamond extends Shape {
    private int[] x,y;
    private Color colour;

    // Constructs a diamond centered at the given x, y position.
    public Diamond(int x, int y){
        this.x = new int []{x,x-75,x,x+75};
        this.y = new int[]{y,y+150,y+300,y+150};

        colour = new Color((int)(Math.random() * 0x1000000));

    }

    /**
     * Draws the diamond shape using a filled polygon.
     */
    @Override
    void draw(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(colour);
        g2d.fillPolygon(x, y, 4);
    }
    
}
