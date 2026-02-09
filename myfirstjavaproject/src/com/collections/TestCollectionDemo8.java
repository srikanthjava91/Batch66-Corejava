package com.collections;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class TestCollectionDemo8 {

	public static void main(String[] args) {

		System.out.println("main method strated !");
		List<String> l1 = new LinkedList<>();
		l1.add("Abhishek");
		l1.add("Sky");
		l1.add("Sanju");
		l1.add("Hardhik");
		l1.remove("Sanju");
		l1.add("Kuldeep");
		l1.add("Akshar");
		System.out.println(l1);

		List<String> l2 = l1.subList(0, 4);
		l2.add("Srikanth");
		
		System.out.println("*************");
		System.out.println(l1);
		
		

		List<Integer> l = new LinkedList<>();
		l.add(50);
		l.add(20);
		l.add(30);
		l.add(40);
		l.set(2, 100);// 50 20 100 40
		l.remove(l.indexOf(50));// --> 20 100 40
		System.out.println(l.get(1));// 100
		l.remove(1);

		System.out.println("*********");
		Iterator<Integer> itr = l.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());// 50 20 100 40
		}

		System.out.println("*********************");

//		ListIterator<Integer> litr = l.listIterator();
//		while (litr.hasNext()) {
//			System.out.println(litr.next());
//		}
//
//		System.out.println("--------------------------");
//		while (litr.hasPrevious()) {
//			System.out.println(litr.previous());
//		}

	}

}
