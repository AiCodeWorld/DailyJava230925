package org.Encapsulation;

public class NewEmployeeDriver 
{
    public static void main(String[] args) 
    {   	
     	NewEmployee e1 = new NewEmployee("Akash",1011,800000,"Analyst");
    	System.out.println("=====Before changes in name and salary");
    	System.out.println(e1.getName());
    	System.out.println(e1.getSalary());
    	
    	e1.setName("Akash Gopalrao Ingole");
    	e1.setSalary(600000);
    	System.out.println("========After Changes in Name and Salary=========");
    	displaydetails(e1);
    	
	}
    
    public static void displaydetails(NewEmployee e)
    {
    	// calling the getter methods to fetch the values
    	System.out.println(e.getName());
    	System.out.println(e.getEmpid());
    	System.out.println(e.getSalary());
    	System.out.println(e.getDesignation());
    	e.working();
    	System.out.println("=========================================================");
    	
    }
}