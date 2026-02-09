package com.langfundamentals.constructors;

public class Laptop {

	String model;
	String brand;
	double price;
	int ram;

	public Laptop(String model, String brand, double price, int ram) {
		this.model = model;
		this.brand = brand;
		this.price = price;
		this.ram = ram;
	}

	public Laptop() {
		System.out.println("No arg constructor called !!");
	}

	public static void main(String[] args) {
		System.out.println("main method started !!");

		Laptop l1 = new Laptop("Intel Graphics", "DELL", 100000.00, 16);
		l1.displayLaptopDetails();

		Laptop l2 = new Laptop();
		l2.displayLaptopDetails();

	}

	void displayLaptopDetails() {
		System.out.println("********************");
		System.out.println("Laptop Model " + model);
		System.out.println("Laptop Brand " + brand);
		System.out.println("Laptop Price : " + price);
		System.out.println("Ram size : " + ram);
	}

}
