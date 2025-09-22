package com.java.qsp.intrv.prg;

import java.util.Scanner;

public class Project {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int MyNumber = (int) (Math.random() * 100);
		int UserNumber = 0;
		do {
			System.out.println("Guess My Number(1-100):");
			UserNumber = sc.nextInt();

			if (UserNumber == MyNumber) {
				System.out.println("WhooHoo==Correct Number");
			} else if (UserNumber > MyNumber) {
				System.out.println("Your Number is too large : ");
			} else {
				System.out.println(" Your Number is too small");
			}
		} while (UserNumber >= 0);
		System.out.print("My Number Was : ");
		System.out.println(MyNumber);
	}

}
