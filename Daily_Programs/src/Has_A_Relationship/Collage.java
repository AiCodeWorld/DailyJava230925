package Has_A_Relationship;

//Lazy instantiation
public class Collage 
{
 int id;
 String name;
 String location;
 Student s;

public Student admission(int id, String name,int age)
{
	s = new Student(id, name, age);
	return s;
}

}

