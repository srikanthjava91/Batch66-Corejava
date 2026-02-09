package com.arrays;

public class Laptop {

	String brand;
	double price;
	int ram;

	@Override
	public String toString() {
		return "Laptop [brand=" + brand + ", price=" + price + ", ram=" + ram + "]";
	}

	public Laptop(String brand, double price, int ram) {
		this.brand = brand;
		this.price = price;
		this.ram = ram;
	}
}
