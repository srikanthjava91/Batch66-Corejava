package com.collections;

import java.util.SortedSet;
import java.util.TreeSet;

public class TestCollectionDemo15 {

	public static void main(String[] args) {

//		 TreeSet will give ClassCastExceptiin Integer cannot cast into String
//		java.lang.ClassCastException: class java.lang.Integer cannot be cast to class java.lang.String 
		SortedSet<Object> ss = new TreeSet<>();
		ss.add(18);
		ss.add(18);
		ss.add(18);

		ss.add(1);
		ss.add(7);
		ss.add(4);
		ss.add(45);
		ss.add(33);
		ss.add(9);
		ss.add(8);
//		ss.add("A");

		System.out.println(ss);
		System.out.println(ss.first());
		System.out.println(ss.last());
		System.out.println(ss.subSet(7, 33));
		System.out.println(ss.tailSet(18));// 18 33 45
		System.out.println(ss.headSet(18));// 1 4 7 8 9
		System.out.println(ss.reversed());

	}

}
