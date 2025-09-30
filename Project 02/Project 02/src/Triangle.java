import java.awt.*;
/**
 * Represents a triangle drawn using fillPolygon.
 * It is a triangle pointing upward with a random fill color.
 */

public class Triangle extends Shape {
    private int[] x,y;
    private Color colour;

    // Constructs a triangle centered on the given x, y position.
    public Triangle(int x, int y){
        this.x = new int []{x,x-125,x+125};
        this.y = new int[]{y,y+250,y+250};

        colour = new Color((int)(Math.random() * 0x1000000));

    }

    /**
     * Draws the triangle using a filled polygon.
     */
    @Override
    void draw(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(colour);
        g2d.fillPolygon(x, y, 3);
    }
    
}
