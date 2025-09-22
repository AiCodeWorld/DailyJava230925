package com.java.qsp.intrv.prg;

public class Break {
	public static void main(String[] args) {
		int i = 0;
		while (true) {
			if (i == 3) {
				i = i + 1;
				continue; // This will skip the 3 from the loop
			}

			System.out.println(i);
			i = i + 1;
			if (i > 5)
				break; // the program will stop executing and come out of loop

		}
	}
}
