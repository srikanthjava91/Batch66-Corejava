package com.collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public class TestMapDemo1 {

	public static void main(String[] args) {

		Map<Integer, String> cricketerNames = new HashMap<>();
		cricketerNames.put(4, "Abhishek");
		cricketerNames.put(45, "Rohit");
		cricketerNames.put(77, "Gill");
		cricketerNames.put(7, "Dhoni");
		cricketerNames.put(7, "Srikanth");
		cricketerNames.put(18, "Kohli");

		//the previous value associated with key, 
//		or null if there was no mapping for key
		System.out.println(cricketerNames.put(1, "Rahul"));//null
		System.out.println(cricketerNames.put(1, "SuryaVamsi"));//Rahul
		System.out.println(cricketerNames);
		
		Set<Entry<Integer, String>> entries = cricketerNames.entrySet();
		for (Entry<Integer, String> entry : entries) {
			System.out.println(entry.getKey() + ": " + entry.getValue());
		}

	}

}
