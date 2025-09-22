package Has_A_Relationship;

public class Car2 
{
   String modelname;
   double price;
   
  // creating object of engine class in car class 
  private Engine2 e2 = new Engine2(800);
  
  //getter method 
  public Engine2 getEngine2()
  {
	  return e2;
  }
    
   // constructor with parameter
   Car2(String modelname,double price)
   {
	   this.modelname= modelname;
	   this.price=price;
   }
   
}
