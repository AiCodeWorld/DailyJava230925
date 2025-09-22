package Inheritance;

public class Triangle_Multilevel extends MultiLevel_Shape
{ 
	double height;
	double base;
	
	public void Triangle()
	{
		System.out.println("Triangle Method");
	}
	
	public Triangle_Multilevel()
	{
		super();
		System.out.println("NP Constructor");
	}
	public Triangle_Multilevel(double height, double base)
	{
		this.height = height;
		this.base = base;	
	}
	
}
