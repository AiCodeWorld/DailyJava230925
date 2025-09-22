package Has_A_Relationship;

public class User 
{
   public static void main(String[] args) 
   {
	Car c = new Car();
	System.out.println(c.Brand);
	c.drive();
	System.out.println(c.e.cc);
	System.out.println(c.e.milage);
	c.e.performance();
   }	
}
