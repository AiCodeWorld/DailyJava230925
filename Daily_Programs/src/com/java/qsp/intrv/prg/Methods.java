package com.java.qsp.intrv.prg;

public class Methods {
	public static void printmethod(){
		System.out.println("Print() method");
	}
	public static void PrintName(String name){
		System.out.println(name);
	}
	public static void AddNumber(int a,int b) {
		int sum = a + b;
		System.out.println("Sum of a + b : " + sum);	
	}
	public static void main(String[] args)
	{
	//	printmethod();
	//	printmethod();
		
	//	PrintName("Rahul");
	//	PrintName("Aniket");
		
		AddNumber(30,50);
		AddNumber(40,60);
		
	}

}
