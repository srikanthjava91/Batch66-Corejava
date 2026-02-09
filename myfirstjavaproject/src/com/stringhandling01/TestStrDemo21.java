package com.stringhandling01;

class Dog {
	String name = "Puppy";

	@Override
	public String toString() {
		return "Name : " + name;
	}

}

public class TestStrDemo21 {

	public static void main(String[] args) {
		System.out.println("main method started !");
		
		String s = new String();
		System.out.println(s);

		Dog d = new Dog();
		System.out.println(d);// Address of the Object
		System.out.println(d.toString());

		String str = "Srikanth";
		System.out.println(str.substring(2));// ikanth

//		beginIndex the beginning index, inclusive.
//		endIndex the ending index, exclusive.
		System.out.println(str.substring(4, 7));// ant

	}

}
