package com.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class TestCollectionDemo4 {

	public static void main(String[] args) {

		Collection<String> cricketers = new ArrayList<>();

		cricketers.add("Rohit");
		cricketers.add("Gill");
		cricketers.add("Virat");
		cricketers.add("Rahul");
		cricketers.add("Jadeja");
		cricketers.add("Hardik");
		cricketers.add("Siraj");

//		for(String s:cricketers) {
//			System.out.println(s);
//		}

		Iterator<String> itr = cricketers.iterator();
		while (itr.hasNext()) {
			String i = itr.next();
			if (i == "Hardik") {
				itr.remove(); // SAFE removal
			}
		}

		System.out.println(cricketers);

	}

}
