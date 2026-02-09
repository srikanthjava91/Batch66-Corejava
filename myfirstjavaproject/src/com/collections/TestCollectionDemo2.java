package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo2 {

	public static void main(String[] args) {

		Collection<String> boys = new ArrayList<>();

		boys.add("Raju");
		boys.add("Nithin");
		boys.add("Bhanu");
		boys.add("Madhu");
		boys.add("Ramesh");
		boys.add("Kiran");

		Collection<String> girls = new ArrayList<>();
		girls.add("Sowmya");
		girls.add("Shriya");
		girls.add("Alekhya");
		girls.add("Jahnavi");
		girls.add("Durga");

		Collection<String> students = new ArrayList<>();
		students.addAll(boys);
		students.addAll(girls);

//		boys.clear();
		System.out.println(students);
		System.out.println(boys);

		students.removeAll(boys);
		System.out.println("******************");

		System.out.println(students.contains("Ramesh"));// true
		System.out.println(students.containsAll(girls));

		System.out.println(students.isEmpty());

		System.out.println(students);

//		for (String st : students) {
//			System.out.println(st);
//		}
	}
}
