package com.java.qsp.intrv.prg;

public class Student 
{
     String name;
     int sid;
     String course;
     char gender;
         
     public void studying() 
     {
         System.out.println(name + " is studying in "+ course+ " course");	 
     }
     
     Student(String name,int sid,String course,char gender)
     {
    	 this.name=name;
    	 this.sid=sid;
    	 this.course=course;
    	 this.gender=gender;
     }
     
}

 
