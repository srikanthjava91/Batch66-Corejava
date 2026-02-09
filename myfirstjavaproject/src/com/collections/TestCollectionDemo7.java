package com.collections;

import java.util.ArrayList;
import java.util.List;

public class TestCollectionDemo7 {

	public static void main(String[] args) {
		System.out.println("main method started ");

		List<Integer> numbers = new ArrayList<>();// 10--> 11th --> 15 ---> 16th --> 22
		System.out.println(numbers.size());// 0
		numbers.add(1);
		numbers.add(4);
		numbers.add(1);
		numbers.add(4);

		System.out.println(numbers.size());// 3
//		numbers.add(6, 10);

		System.out.println(numbers);// [1 4 5 6 8 10 12 14 null]
	}
}
