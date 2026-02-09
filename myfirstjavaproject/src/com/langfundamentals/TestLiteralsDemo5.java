package com.langfundamentals;

public class TestLiteralsDemo5 {

	public static void main(String[] args) {
		////Whenever we want to store nothing to any object then we must need to choose null
		String s = null;
//		int i = null; 
		
		System.out.println(s.length());//NPE
		
		String s1 = "Java is simple";// String Literals
		// Type mismatch: cannot convert from String to StringBuffer
//		StringBuffer sb = "Hello Guys, Good morning";
		String s2 = new String("Good morning");// String Object

		System.out.println(s1);
		System.out.println(s2);

		// boolean Literals
		boolean b1 = true;
//		boolean b2 = 0;
//		boolean b3 = 1;
//		boolean b4 = TRUE;
//		boolean b5 = False;
//		boolean b6 = "true";
//		boolean b7 = "False";

//		if (b1) {
//			System.out.println("Hello ");
//			System.out.println("Hello ");
//			System.out.println("Hello ");
//		}

	}
}
