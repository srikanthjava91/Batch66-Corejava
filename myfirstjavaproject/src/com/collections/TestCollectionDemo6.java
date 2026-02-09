package com.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

//length vs length() vs size 

public class TestCollectionDemo6 {

	public static void main(String[] args) {
		
		Collection<String> names = new ArrayList<>();
        names.add("Java");
        names.add("Python");
        names.add("C++");

        // Convert Collection to Array
        String[] arr1 = names.toArray(new String[0]);

        // Print array
        for(String s : arr1) {
            System.out.println(s);
        }
		

		Collection<Integer> c1 = new ArrayList<>();
		c1.add(10);
		c1.add(18);
		c1.add(15);
		c1.add(16);
		c1.add(35);
		c1.add(45);
		System.out.println(c1.size());

		// Collection to an array
		Object[] arr = c1.toArray();//
		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}

		System.out.println("**************");

		for (Object a : arr) {
			System.out.println(a);
		}

	}

}
