/**
 * This program represents a rectangle.
 * 
 * @author: Derek G Cannon
 * @version: 8/22/2023
 */

public class Triangle
{
    // instance variables
    private double base;
    private double height;
    
    // constructor method
    public Triangle(double b, double h)
    {
        base = b;
        height = h;
    }

    // method that calculates area
    public void calculateArea()
    {
        System.out.println("Area is: " + (base * height * 0.5));
    }
}
