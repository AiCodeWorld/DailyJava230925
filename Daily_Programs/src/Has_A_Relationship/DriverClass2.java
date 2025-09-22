package Has_A_Relationship;

public class DriverClass2
{
   public static void main(String[] args) 
   {
	   Department d = new Department();
	   System.out.println(d);
	   System.out.println(d.nameOfDept);
	   System.out.println(d.id);
	   System.out.println(d.location);
	   System.out.println(d.e);
	   
	   d.complaints(100,"Akshay","Engg");
	   System.out.println(d.e);
	   d.e.working();
	  
   }
}
