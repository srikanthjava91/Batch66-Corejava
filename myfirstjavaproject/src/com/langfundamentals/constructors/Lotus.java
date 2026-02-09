package com.langfundamentals.constructors;

class Flower {
	String name = "Rose";

	Flower() {
		System.out.println("no arg cons");
	}

	Flower(String name) {
		System.out.println("one arg constructor called from Flower");
	}

	public static void main(String[] args) {
		System.out.println("main method started from Flower!");
	}
}

public class Lotus extends Flower {
	String color;
	String name = "Lotus";

	Lotus(String color) {
		this.color = color;
		System.out.println("one arg constructor called ");
	}

	public static void main(String[] args) {
		System.out.println("main method started from Lotus!");
		Lotus l = new Lotus("white");
		l.show();
	}

	void show() {
		System.out.println(this.name);
		System.out.println(super.name);
	}

}
