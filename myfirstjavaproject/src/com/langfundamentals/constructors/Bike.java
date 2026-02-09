package com.langfundamentals.constructors;

public class Bike {

	String name;
	double price;
	String color;

	Bike(String name, double price, String color) {
		System.out.println("Three arg parameterized constructor called ");
		this.name = name;
		this.price = price;
		this.color = color;

	}

	// Two arg Parameterized constructor
	Bike(String name, double price) {
		System.out.println("Two arg parameterized constructor called ");
		this.name = name;
		this.price = price;
	}

	// no arg constructor
	Bike() {
		System.out.println("No arg constructor called ");
		name = "unknown";
		price = 50000.00;
		color = "unknown";
	}

	public static void main(String[] args) {
		System.out.println("main method started ");
		Bike b = new Bike();
		b.display();

		Bike b1 = new Bike("FZ-s", 200000.00);
		b1.display();

		Bike b2 = new Bike("RE", 300000.00, "Black");
		b2.display();

	}

	void display() {
		System.out.println("**********************");
		System.out.println("display method called for Bike");
		System.out.println("Name of the Bike : " + name);
		System.out.println("Price of the Bike : " + price);
		System.out.println("Color of the Bike : " + color);
	}

}
