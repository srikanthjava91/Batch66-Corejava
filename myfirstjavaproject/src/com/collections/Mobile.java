package com.collections;

public class Mobile implements Comparable<Mobile> {

	String brand;
	String model;
	double price;

	@Override
	public String toString() {
		return "Mobile [brand=" + brand + ", model=" + model + ", price=" + price + "]";
	}

	public Mobile(String brand, String model, double price) {
		this.brand = brand;
		this.model = model;
		this.price = price;
	}

	@Override
	public int compareTo(Mobile o) {

		return this.brand.compareTo(o.brand);

//		if (this.price < o.price) {
//			return 1;
//
//		} else if (this.price > o.price) {
//			return -1;
//		} else {
//			return 0;
//		}

	}

}
