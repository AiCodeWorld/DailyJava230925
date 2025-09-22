package org.qsp.java.interfacee;

public class DriverClass
{
    public static void main(String[] args)
    {
	   C obj1 = new C();
	   obj1.test1();// class c concrete methods
	   obj1.test2();// class c concrete methods
	   
	   I1 obj2 = obj1;//upcasting
	   obj2.test1(); // test1() implementation // of interface I1
	   //obj2.test2();//CTE
	   
	   I2 obj3 = obj1;//upcasting
	   obj3.test2(); //test2() implementattion // of interface I2
	   //obj3.test1();//CTE
	}
}
