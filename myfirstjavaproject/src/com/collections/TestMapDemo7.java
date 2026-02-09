package com.collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Set;

public class TestMapDemo7 {

	public static void main(String[] args) {

		Map<Integer, String> map = new ConcurrentHashMap<>();

		map.put(1, "j2se");
		map.put(4, "j2ee");
		map.put(2, "spring");
		map.put(5, "spring boot");
		map.put(3, "microservicses");

		Set<Entry<Integer, String>> entries = map.entrySet();

		for (Entry<Integer, String> entry : entries) {
			System.out.println(entry.getKey() + "-> " + entry.getValue());
			map.put(6, "jsp");

		}

	}

}
