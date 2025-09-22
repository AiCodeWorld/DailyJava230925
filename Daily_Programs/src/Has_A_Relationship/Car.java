package Has_A_Relationship;

// Early inststiation
public class Car 
{
   String Brand = "BMW";
   String VehicalNo = "MH01EQ7860";
   String Color = "White";
   
   Engine e; // initialize and create the object of engine by using constructor or initialize
   //
   {
	   e = new Engine();
   }
   //
   Car()
   {
	   System.out.println("Car Constructor"); 
   }
   public void drive()
   {
	   System.out.println("Drive method");
   }
}
