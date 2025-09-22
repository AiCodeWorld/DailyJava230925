package Has_A_Relationship;

public class DriverClass 
{
    public static void main(String[] args) 
    {
    	Collage c = new Collage();
    	System.out.println(c);
    	System.out.println(c.id);
    	System.out.println(c.name);
    	System.out.println(c.location);    	
    	System.out.println(c.s);
    	
    	c.admission(1, "ANI", 30);
    	System.out.println(c.s);
    	c.s.bunk();
	}
}
