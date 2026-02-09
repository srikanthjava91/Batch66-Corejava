package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo5 {

	public static void main(String[] args) {

		Collection<String> fruits = new ArrayList<>();

		fruits.add("Orange");
		fruits.add("Mango");
		fruits.add("Banana");
		fruits.add("Apple");
		fruits.add("Guava");
//		fruits.remove("Apple");

		Collection<String> vegetables = new ArrayList<>();
		vegetables.add("Tomato");
		vegetables.add("Potato");
		vegetables.add("Drumsticks");
		vegetables.add("Brinjal");
		vegetables.add("Banana");

//		Retains only the elements in this collection that are contained in the specified collection
//		In other words, removes from this collection all of its elements that are not contained in the specified collection.
		vegetables.retainAll(fruits);
		System.out.println(vegetables);//

	}

}
