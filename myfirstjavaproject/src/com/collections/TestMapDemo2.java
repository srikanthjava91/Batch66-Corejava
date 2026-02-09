package com.collections;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class TestMapDemo2 {

	public static void main(String[] args) {
		Map<String, String> map = new LinkedHashMap<>();

		map.put("A", null);
		map.put("B", null);
		map.put(null, "JNTU");
		map.put(null, "KPHB");
		map.put("TG", "Telangana");
		map.put("AP", "Andhrapradhesh");
		map.put("KA", "Karnataka");
		map.put("TN", "Tamil Nadu");
		map.put("KL", "Kerala");
		map.put("MH", "Maharashtra");
		map.put("GJ", "Gujarat");
		map.put("RJ", "Rajasthan");

		System.out.println(map.get("TG"));
		System.out.println(map.values());
		System.out.println(map.keySet());//

		System.out.println(map);

		System.out.println("***********************");

		Set<Entry<String, String>> entries = map.entrySet();
		for (Entry<String, String> entry : entries) {
			System.out.println(entry.getKey() + ": " + entry.getValue());
		}

	}

}
