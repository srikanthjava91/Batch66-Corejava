package com.collections;

import java.util.HashMap;
import java.util.Map;

public class TestMapDemo6 {

	public static void main(String[] args) {

		Map<Integer, String> map = new HashMap<>();

		map.put(1, "j2se");
		map.put(4, "j2ee");
		map.put(2, "spring");
		map.put(5, "spring boot");
		map.put(3, "microservicses");

		System.out.println(map);

	}
}
