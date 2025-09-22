package Inheritance;

public class Hierarchial_Main 
{
    public static void main(String[] args) 
    { // Accessing rectangle and shape class
    	Hierarchial_Rectangle rt = new Hierarchial_Rectangle();
    	System.out.println(rt.height);
    	System.out.println(rt.width);
    	rt.Rectangle();
    	rt.shape();
    	System.out.println("=========================================================");
        
    	// Accessing Square and shape class
    	Hierarchial_Square sq = new Hierarchial_Square();
    	System.out.println(sq.side);
    	sq.square();
    	sq.shape();
    	System.out.println("=========================================================");
    	
    	// Accessing Circle and shape class
    	Hierarchial_Circle cq = new Hierarchial_Circle();
    	System.out.println(cq.radius);
    	cq.radius();
    	sq.shape();
    	System.out.println("=========================================================");
    	
    	// Accessing Triangle and shape class
    	Hierarchial_Triangle tr = new Hierarchial_Triangle();
    	System.out.println(tr.base);
    	System.out.println(tr.height);
    	tr.Triangle();
    	tr.shape();
    	System.out.println("=========================================================");
    	
	}
}
