package Has_A_Relationship;

public class CarDriver 
{
   public static void main(String[] args) 
   {
	   Car2 c2 = new Car2("Nexa Ignis",800000);
	   System.out.println(c2.modelname);
	   System.out.println(c2.price);
	   System.out.println(c2.getEngine2());
	   System.out.println(c2.getEngine2().getcc());
   }
}
