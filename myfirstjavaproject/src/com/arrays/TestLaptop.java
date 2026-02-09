package com.arrays;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class TestLaptop {

	public static void main(String[] args) {

		Laptop l1 = new Laptop("Dell", 70000.00, 8);
		Laptop l2 = new Laptop("HP", 60000.00, 8);
		Laptop l3 = new Laptop("Asus", 50000.00, 16);
		Laptop l4 = new Laptop("Lenovo", 65000.00, 16);
		Laptop l5 = new Laptop("MAC", 170000.00, 32);

		List<Laptop> laptopList = Arrays.asList(l1, l2, l3, l4, l5);

		Comparator<Laptop> c = new Comparator<Laptop>() {

			@Override
			public int compare(Laptop o1, Laptop o2) {
				if (o1.price < o2.price) {
					return -1;
				} else if (o1.price > o2.price) {
					return 1;
				} else {
					return 0;
				}
			}

		};

		Collections.sort(laptopList, c);

		for (Laptop l : laptopList) {
			System.out.println(l);
		}

	}

}
