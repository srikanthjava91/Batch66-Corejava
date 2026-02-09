package com.stringhandling01;

public class TestStrDemo17 {

	public static void main(String[] args) {

		String str = String.join(",", "Java", "is", "simple", "in", "Vcube");
		System.out.println(str);

		String s1 = "Java is simple in vcube JNTU Hyderabad 500072";
		String[] str1 = s1.split("\\s");
		int count = 0;
		for (String s : str1) {
			System.out.println(s);
			count++;
		}

		System.out.println(count);

	}

}
