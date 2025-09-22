package abstraction;

public class Driver1
{
  public static void main(String[] args)
  {
	 RK ranbir = new RK();
	 ranbir.sound();// concrete method of RK //PAA PAA
	 
	 Animal a = ranbir;// upcasting
	 a.sound();// abstact method of animal class but implemntation will
	           // same i.e // PAA PAA
  }
}
