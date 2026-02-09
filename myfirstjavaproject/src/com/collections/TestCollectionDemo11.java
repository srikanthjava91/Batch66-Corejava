package com.collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class TestCollectionDemo11 {

	public static void main(String[] args) throws InterruptedException {
		System.out.println("main method started !");

		List<Integer> numbers = new ArrayList<>();
		numbers.add(10);
		numbers.add(20);
		numbers.add(30);
		numbers.add(40);
		numbers.add(50);
		System.out.println(numbers);

//		for (int n : numbers) {
//			System.out.print(n + " ");
//			numbers.add(100);
//		}

//		Iterator<Integer> itr = numbers.iterator();
//		while (itr.hasNext()) {
//			System.out.println(itr.next());
//			numbers.add(100);
//		}

		for (int i = 0; i < numbers.size(); i++) {
			System.out.print(numbers.get(i) + " ");
			numbers.add(100);
			Thread.sleep(100);
		}

		System.out.println("**************");
		System.out.println(numbers);
	}
}
