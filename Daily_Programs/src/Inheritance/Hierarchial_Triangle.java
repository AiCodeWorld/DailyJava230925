package Inheritance;

public class Hierarchial_Triangle extends Hierarchial_Shape
{ 
	double height = 4500;
	double base = 5500;
	
	public void Triangle()
	{
		System.out.println("Traingle method");
	}
	
	Hierarchial_Triangle()
	{
		super();
		System.out.println("Hierarchial_Triangle Constructor");
	}
	Hierarchial_Triangle(double height, double base)
	{
		super();
		this.height=height;
		this.base=base;
	}
}
