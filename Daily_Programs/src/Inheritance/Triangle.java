package Inheritance;

public class Triangle extends SingleLevel_Shape
{
   double height=10;
   double base=20;
   
   public Triangle()
   {
	   super();
	   System.out.println("Triangle Constructor");
   }
   public Triangle(double height, double base)
   {
	   this.height=height;
	   this.base=base;
   }
}
