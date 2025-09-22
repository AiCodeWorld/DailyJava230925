package Inheritance;

public class Hierarchial_Rectangle extends Hierarchial_Shape 
{
    double height = 50;
    double width = 30;
    
    public void Rectangle()
    {
    	System.out.println("Rectangle method");
    }   
    Hierarchial_Rectangle()
    {   
    	super();
    	System.out.println("NP Hierarchial_Rectangle Construtor");
    }
    Hierarchial_Rectangle(double height, double width)
    {
        super();
        this.height=height;
        this.width=width;
        System.out.println("P Hierarchial_Rectangle Constructor");
    }
}
