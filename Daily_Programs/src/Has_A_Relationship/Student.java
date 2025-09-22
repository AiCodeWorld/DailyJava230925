package Has_A_Relationship;

public class Student 
{
   int id;
   String name;
   int age;
   
   Student()
   {
	   System.out.println("NP constructor");
   }
   
   Student(int id, String name,int age)
   {
	    this.id=id;
	    this.name=name;
	    this.age=age;
   }
   public void bunk()
   {
	  System.out.println("Bunk()"); 
   }
}
