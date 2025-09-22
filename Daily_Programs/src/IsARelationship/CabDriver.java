package IsARelationship;

import java.util.Scanner;

public class CabDriver
{
    public static void main(String[] args)
    {
    	Cab c = null;
	    System.out.println("+++++++++++++Welcome to Cab Service++++++++++++++++++");
	    System.out.println();
	    System.out.println("1.  mini");
	    System.out.println("2.  Sedan");
	    System.out.println("3.  SUV");
	    System.out.println("4.  Luxury");
	    
	    System.out.println("Enter your choice: ");
	    Scanner sc = new Scanner(System.in);
	    int choice = sc.nextInt();
	    switch(choice)
	    {
	    case 1:
	    {
	    	c = new mini();
	    	break;
	    }
	    case 2:
	    {
	    	c = new Sedan();
	    	    break;
	    }
	    case 3:
	    {
	    	c = new SUV();
	    	    break;
	    }
	    case 4:
	    {
	    	 c = new Luxury();
	    	 break;
	    }
	       default:
	      {
	    	   System.out.println("Invalid choice");
	      }
	      if(c instanceof mini){
	    	  System.out.println((mini)c.price +" Rs per KM");
	      }
	      if(c instanceof Sedan){
	    	  System.out.println((Sedan)c.price + " Rs per KM");
	      }
	      if(c instanceof SUV){
	    	  System.out.println((SUV)c.price + " Rs per KM");
	      }
	      if(c instanceof Luxury){
	    	  System.out.println((Luxury)c.price + " Rs per KM");
	      }
	      sc.close();
    }
 }
}
