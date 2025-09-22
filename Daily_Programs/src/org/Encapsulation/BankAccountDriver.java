package org.Encapsulation;

public class BankAccountDriver 
{
    public static void main(String[] args) 
    {
       BankAccount ba = new BankAccount("Bank Of India",7897897878l,50000,786786);
       System.out.println(ba.BankName);
       System.out.println("Account No :"+ba.BankAcNo);
       ba.chekBalance(786786);
       ba.deposit(500);
	}
}
