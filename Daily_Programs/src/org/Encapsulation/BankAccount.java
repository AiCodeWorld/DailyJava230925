package org.Encapsulation;

// We are going to perform encapsulation using getter and setter with validations
	public class BankAccount 
	{
		String BankName;
		long BankAcNo;
		private double balance;
		private int pin;
		
		//providing a readability access with getter but modified way than standard.
		
		public void chekBalance(int pin)
		{
			if(this.pin == pin)
			{
				System.out.println("Balance :"+balance);
			}
			else
			{
				System.out.println("Invalid pin, can't disclose the balance");
			}
		}
		
		// providing writable access with setter but modified way than standard
		// setter for deposit
		public void deposit(double depositAmt)
		{
			if(depositAmt > 0)
			{
				this.balance = balance + depositAmt;
				System.out.println("Amount deposited successfully");
			}
			else
			{
				System.out.println("Invalid Amount !!!, Please check amount you have enterd");
			}
		}	
			// providing writable access with setter but modified way than standard
			// setter for withdrawal
			
			public void Withdrawl(double withdrawlAmt,int pin)
			{
				if(this.pin==pin)
				{
					if(withdrawlAmt > 0 && withdrawlAmt <= balance)
					{
						this.balance = balance - withdrawlAmt;
						System.out.println("Amount withdrawl successfully");
					}
					else
					{
						System.out.println("Invalid Amount!!!, Check Amount that you have Enterd");
					}
			    }
					else 
					{
						System.out.println("Invalid Pin!!!, can't perform withdrawl operation");
					}
				}
				
		
		// parameterized constructor
		BankAccount(String BankName,long BankAcNo,double balance,int pin)
		{
			this.BankName=BankName;
			this.BankAcNo=BankAcNo;
			this.balance=balance;
			this.pin=pin;
		}
		
	}
