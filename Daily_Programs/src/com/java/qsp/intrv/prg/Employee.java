package com.java.qsp.intrv.prg;

// The program is using encapsulation without data hiding and without getter and setter method....

public class Employee 
{
	//  Global variables
	
		String name;
		int empid;
		double salary;
		String designation;
	
    // methods
    public void working()
    {
    	System.out.println(name +" is working as "+ designation);
    }
   
    // initialize using parameterized constructor
    Employee(String name,int empid,double salary,String designation)
    {
    	this.name = name;
    	this.empid = empid;
    	this.salary = salary;
    	this.designation = designation;
    }
    
}

