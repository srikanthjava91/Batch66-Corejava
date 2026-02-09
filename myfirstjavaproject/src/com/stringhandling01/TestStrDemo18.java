package com.stringhandling01;

import java.util.ArrayList;
import java.util.List;

public class TestStrDemo18 {

	public static void main(String[] args) {
		System.out.println("mian method started ");

		String a1 = String.valueOf(100);
		System.out.println(a1 + 100);// 100100

		List<Integer> l = new ArrayList<>();
		l.add(100);

		String str = "Good morning, Have a nice day, All the best ";

//		length vs length() vs size()
//		where length is a special variable to provide size of an array.
//		length() is method to provide size of a String
//		size() is a method from Collection or List interface to provide Size of the Collection.
		System.out.println(str.length());// 44

		String[] astr = str.split("\\s");
		for (String s : astr) {
			System.out.println(s);
		}
	}
}
