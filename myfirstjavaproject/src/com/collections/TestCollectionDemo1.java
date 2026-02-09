package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo1 {

	public static void main(String[] args) {

		Object[] obj = { 10, "Srikanth" };

		for (Object o : obj) {
			System.out.println(o);
		}
		System.out.println("**************");

		// Cannot instantiate the type Collection
//		Collection c1 = new Collection();

//		Collection is a raw type. 
//		References to generic type Collection<E> should be parameterized
		Collection<Integer> c1 = new ArrayList<>();

		c1.add(10);
		c1.add(20);
		c1.add(60);
		c1.add(40);
		c1.add(30);
		c1.add(10);

		for (Integer i1 : c1) {
			System.out.println(i1);
		}

//		System.out.println(c1);
	}
}
