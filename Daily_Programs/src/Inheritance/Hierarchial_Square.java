package Inheritance;

public class Hierarchial_Square extends Hierarchial_Shape
{
    double side = 100;
    
    public void square()
    {
    	System.out.println("Hierarchial_square method");
    }
    Hierarchial_Square()
    {   
    	super();
    	System.out.println("Np Hierarchial_Square Constructor");
    }
    Hierarchial_Square(double side)
    {
    	super();
    	this.side=side;
    	System.out.println("P Hierarchial_Square Constructor");
    }
     
}
