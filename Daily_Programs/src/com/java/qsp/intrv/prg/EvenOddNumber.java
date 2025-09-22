package com.java.qsp.intrv.prg;

import java.util.Scanner;

public class EvenOddNumber {
	public static void main(String[] args) {
		Scanner Sc = new Scanner(System.in);
		System.out.println("Enter the Number : ");
		int n = Sc.nextInt();

		if (n % 2 == 0) {
			System.out.println("This is even Number :");
		} else {
			System.out.println("The Number is Odd Number:");
		}
	}
}
