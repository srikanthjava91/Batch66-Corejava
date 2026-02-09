package com.logicalstatements.loops;

//break & continue
public class TestLPDemo9 {

	public static void main(String[] args) {
		System.out.println("main method started ");

		for (int i = 0; i <= 10; i++) {
			if (i == 5) {
				break;
			}
			System.out.println(i);
		}

		for (int i = 0; i <= 10; i++) {
			if (i == 5) {
				continue;
			}
			System.out.println(i);
		}
	}
}
