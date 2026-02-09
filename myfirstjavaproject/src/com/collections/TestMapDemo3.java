package com.collections;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.Set;

//WAP to print each character count from given String..?
//input : aabbccc
//Character Integer --> a=2 b=2 c =3
public class TestMapDemo3 {

	public static void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String : ");
		String str = sc.nextLine();// Javaa

		Map<Character, Integer> map = new LinkedHashMap<>();
		char[] ach = str.toCharArray();

		for (char ch : ach) {
			if (map.containsKey(ch)) {
				map.put(ch, map.get(ch) + 1);
			} else {
				map.put(ch, 1);// J =1,a=2,v=1
			}
		}

		Set<Entry<Character, Integer>> entries = map.entrySet();
		for (Entry<Character, Integer> entry : entries) {
			System.out.println(entry.getKey() + " : " + entry.getValue());
		}

	}

}
