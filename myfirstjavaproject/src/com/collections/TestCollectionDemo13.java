package com.collections;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class TestCollectionDemo13 {

	public static void main(String[] args) {
		System.out.println("main method started !!");

//		Map<Integer, Integer> m = new HashMap<>();
//		m.put(1, 10);
//		m.put(2, 40);
//		m.put(3, 10);
//		System.out.println(m);

		Set<Object> s = new HashSet<>(32, 0.5F);

		s.add(10);// 10
		s.add(15);// 15
		s.add(17);// 1
		s.add(32);// 0
		s.add(36);// 4
		s.add(66);// 2
		s.add(64);// 0
		s.add(63);// 15
		s.add(15);// 15
		s.add(12);
		s.add(13);
		s.add(14);
		s.add(11);
		s.add(21);
		s.add(16);
		s.add(19);
		s.add("Srikanth");

		// 32 64 17 66 36 10 63 15
		System.out.println(s);

	}

}
