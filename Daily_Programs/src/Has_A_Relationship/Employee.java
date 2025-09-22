package Has_A_Relationship;

public class Employee 
{
    int Eid = 100;
    String name = "Akshay";
    String Designation = "Engg";
    
    Employee()
    {
    	System.out.println("NPC");
    }
    Employee(int Eid,String name, String Designation)
    {
    	this.Eid = Eid;
    	this.name = name;
    	this.Designation = Designation;
    }

    public void working()
    {
    	System.out.println("Working");
    }
}
