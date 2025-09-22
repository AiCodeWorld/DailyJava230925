package Inheritance;

public class Hierarchial_Circle extends Hierarchial_Shape
{
   double radius = 200;
   
   public void radius()
   {
	 System.out.println("Radius method");   
   }
   
   public Hierarchial_Circle()
   {
	   super();
	   System.out.println("Np Hierarchial_Circle Constructor");
   }
   public Hierarchial_Circle(double radius)
   {
	   super();
	   this.radius=radius;
	   System.out.println("P Hierarchial_Circle Constructor");
   } 
}
