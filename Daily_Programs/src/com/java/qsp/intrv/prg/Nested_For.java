package com.java.qsp.intrv.prg;

public class Nested_For {
	public static void main(String[] args) {
		for (int i = 0; i <= 100; i++) {
			if (i % 2 == 0) {
				System.out.println("These Are Even Numbers :" + i);
			} else if (i % 2 != 0) {
				System.out.println("These are odd numbers :" + i);
			}
		}
	}

}
