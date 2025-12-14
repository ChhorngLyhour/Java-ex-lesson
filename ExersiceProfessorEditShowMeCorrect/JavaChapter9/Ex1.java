/*
===========================================================================================================================================================================================================
  Design a class named Rectangle that contains: - Two double fields named width and height. - Constructors that create a rectangle with the specified width and height. The default values are 1 
and 2 for the width and height, respectively. - A method named getArea() that returns the area of this rectangle. - A method named getPerimeter() that returns the perimeter. 
 
Write a test program that creates two Rectangle objects—one with width 4 and height 40 and the 
other with width 3.5 and height 35.7. Display the width, height, area, and perimeter of each 
rectangle. 
===========================================================================================================================================================================================================
 */

public class Ex1 {
//===============================================================================   
    // Nested static class named rectangle
    static class Rectangle {
        // Fields to store the dimensions of the rectangle
        double width;
        double height;
//===============================================================================        
        // default constuctor -> set width to 1.0 & height to 2.0
        //It sets the default values for width and height
        Rectangle() {
            this.width = 1.0; //refers to the current object.
            this.height = 2.0;
        }
//===============================================================================       
        // constructor with parameters: allows setting custom width & heingt
        // means set the object width to the value passed in (4)
        // set the object height -> 5
        Rectangle(double width, double height) {
            this.width = width;
            this.height = height;
        }
//===============================================================================
         // Getter method to return the width
        double gerWidth(){
            return width;
        }
//===============================================================================
        // Getter method to return the height
        double getHeight(){
            return height;
        }
//===============================================================================
        // Method to calculate and return the area of the rectangle
        double getArea() {
            return width * height;
        }
//===============================================================================
        // Method to calculate and return the perimeter of the rectangle
        double getPerimeter() {
            return 2 * (width + height);
        }
    }
//===============================================================================
    public static void main(String[] args) {
        // Create two Rectangle objects with different sizes
        Rectangle rectangle1 = new Rectangle(4, 40);
        Rectangle rectangle2 = new Rectangle(3.5, 35.7);
//===============================================================================
        // Display details for rectangle1
        System.out.println("Rectangle 1 =>");
        System.out.println("Width: " +rectangle1.gerWidth());
        System.out.println("Height: " +rectangle1.getHeight());
        System.out.println("Area: " + rectangle1.getArea());
        System.out.println("Perimeter: " + rectangle1.getPerimeter());
//===============================================================================
        // Display details for rectangle2
        System.out.println("Rectangle 2 =>");
        System.out.println("Area: " + rectangle2.getArea());
        System.out.println("Width: " +rectangle2.gerWidth());
        System.out.println("Heihgt: " + rectangle2.getHeight());
        System.out.println("Perimeter: " + rectangle2.getPerimeter());
    }
}
