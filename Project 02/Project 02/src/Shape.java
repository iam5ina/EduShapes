
import java.awt.*;

/**
 * Abstract base class representing a drawable shape.
 * Subclasses must implement the draw() method using a Graphics object.
 */

abstract class Shape{
    abstract void draw(Graphics g);
}