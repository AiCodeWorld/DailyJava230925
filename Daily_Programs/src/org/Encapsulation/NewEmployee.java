package org.Encapsulation;

public class NewEmployee 
{
    private String name;
    private int empid;
    private double salary;
    private String designation;
    
    public void working()
    {
    	System.out.println(name + "is working as :"+ designation);
    }
    
    // making getter methods to get the values 
    public String getName()
    {
    	return name;
    }
    public int getEmpid()
    {
    	return empid;
    }
    public double getSalary()
    {
    	return salary;
    }
    public String getDesignation()
    {
    	return designation;
    }
    
    // Setter methods to set the values for private members to access them
    
    public void setName(String name)
    {
    	this.name=name;
    }
    public void setEmpid(int empid)
    {
    	this.empid=empid;
    }
    public void setSalary(double salary)
    { 
       this.salary = salary;
    }
    
    // parameterized constructor
    NewEmployee(String name,int empid,double salary,String designation)
    {
    	this.name = name;
    	this.empid = empid;
    	this.salary = salary;
    	this.designation = designation;
    }
    
}
