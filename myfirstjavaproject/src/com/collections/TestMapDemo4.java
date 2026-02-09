package com.collections;

import java.util.IdentityHashMap;
import java.util.Map;

public class TestMapDemo4 {

	public static void main(String[] args) {

//		Map<String, String> m = new HashMap<>();
		Map<String, String> m = new IdentityHashMap<>();

//		String s1 = "Java";
//		String s2 = "Java";

		String s1 = new String("Java");//101
		String s2 = new String("Java");//102
		System.out.println(System.identityHashCode(s1));
		System.out.println(System.identityHashCode(s2));
		
		m.put(s1, "is simple");
		m.put(s2, "is very simple");

		System.out.println(m);

	}

}
