package com.stringhandling01;

//WAP to find characters count, Digits count, vowelsCount & consonants count ..? 
public class TestStrDemo20 {

	public static void main(String[] args) {
		System.out.println("main method started !");

		String str = "Vcube Software solutions JNTU 500072";
		str = str.toLowerCase();

		int charCount = 0;
		int vowelsCount = 0;
		int consonantsCount = 0;

		for (int i = 0; i < str.length(); i++) {
			char c = str.charAt(i);

			if (c >= 'a' && c <= 'z') {
				System.out.print(c + " ");
				charCount++;

				if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
					vowelsCount++;
				} else {
					consonantsCount++;
				}

			}
		}

		System.out.println("character count : " + charCount);
		System.out.println("Vowels count : " + vowelsCount);
		System.out.println("Consonants Count : " + consonantsCount);
	}
}
