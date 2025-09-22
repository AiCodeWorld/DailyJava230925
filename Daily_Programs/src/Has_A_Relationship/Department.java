package Has_A_Relationship;

public class Department
{
    String nameOfDept;
    int id;
    String location;
    Employee e;
    
    public Employee complaints(int Eid,String name,String Designation)
    {
    	e = new Employee(Eid,name,Designation);
    	return e;
    }
    
}
