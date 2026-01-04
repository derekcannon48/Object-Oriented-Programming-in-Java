import java.awt.Rectangle;

/**
 * Demonstrates how to create objects and call methods.  Uses the Rectangle
 * class from the Java library.
 * 
 * @author Derek G Cannon
 * @version 8/29/2023
 */
public class Rectangles
{
    public static void main(String[] args)
    {
        // create some Rectangle objects
        Rectangle rect1 = new Rectangle(10, 10, 20, 30);
        Rectangle rect2 = new Rectangle(20, 40, 40, 50);
        Rectangle rect3 = new Rectangle(0, 0, 100, 200);
        
        // a method acts upon a particular object
        rect1.translate(20, 30);
        System.out.println("rect1 is moved to: " + rect1.toString());
        
        // another example of a method call with params
        rect2.grow(10, 20);
        System.out.println("\nyourRectangle grows to: " + rect2.toString());
        
        // example of a method call with returned value
        System.out.println("\nyourRectangle's height is now: " + rect2.getHeight());
        
        // several object references can point to the same object
        Rectangle rect3_ref = rect3;
        System.out.println("\nrect3 and rect3_ref both point to the same object: " + rect3_ref.toString());
    }
}
