package abstraction;

public class Driver
{
  public static void main(String[] args)
  {
	 L4 obj1 = new L4();
	 obj1.m1();//concrete method of L3 class // Hii, Good Morning
	 obj1.m2();//concrete method of L2 class // m2() of L2 class
	 obj1.m3();//concrete method of L4 class // Had, Lunch??
	 System.out.println("============================================");
	 
	 L3 obj2 = obj1; // upcasting
	 obj2.m1();//concrete method of L3 class  // Hii, Good Morning
	 obj2.m2();//concrete method of L2 class // m2() of L2 class
	 obj2.m3();//concrete method of L4 class // Had, Lunch??
	 System.out.println("============================================");
	 
	 
	 L2 obj3 = obj1;// upcasting
	 obj3.m1();//concrete method of L3 class  // Hii, Good Morning
	 obj3.m2();//concrete method of L2 class // m2() of L2 class
	 //obj3.m3(); //CTE
	 System.out.println("============================================");
	 
	 L1 obj4 = obj1;//upcasting
	 obj4.m1();// abstract method of L3 class // Hii, Good Morning
	 // obj4.m2(); //CTE
	 System.out.println("============================================");
	 
	 L5 obj5 = new L5();// creating object of L5 Class
	 obj5.m1(); // concrete method of L5 class // bye, Good night
	 obj5.m2(); //concrete method of L2 class // m2() of L2 class
	 System.out.println("============================================");
	 
	 L1 obj6 = obj5;//upcasting
	 obj6.m1();// concrete method of L5 class // bye, Good night	
  }
}

