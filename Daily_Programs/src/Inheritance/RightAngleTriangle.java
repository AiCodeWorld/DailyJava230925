package Inheritance;

public class RightAngleTriangle extends Triangle_Multilevel
{
   public RightAngleTriangle()
   {
	   super();
	   System.out.println("RightAngleTriangle constructor");
   }
   public RightAngleTriangle(double height, double base)
   {
	   super(height,base);
   } 
}
