package com.java.qsp.intrv.prg;

public class StudentDriver 
{
    public static void main(String[] args)
    {
    	Student s1 = new Student("Diksha",10002244,"OIC",'F');
    	System.out.println(s1.name);
    	System.out.println(s1.sid);
    	System.out.println(s1.course);
    	System.out.println(s1.gender);
    	s1.studying();
    	System.out.println("+============================================+");
    	
    	Student s2 = new Student("Aniket",100044775,"Testing",'M');
        System.out.println(s2.name);
    	System.out.println(s2.sid);
    	System.out.println(s2.course);
    	System.out.println(s2.gender);
    	s2.studying();
    			
    	
    	
	}
}
