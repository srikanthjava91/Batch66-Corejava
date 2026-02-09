package com.arrays;

public class TestEmployee {

	public static void main(String[] args) {

		System.out.println("main method started ");
		Employee emp1 = new Employee(1, "Raju", 22, 500000.00);
		Employee emp2 = new Employee(2, "Sumanth", 21, 600000.00);
		Employee emp3 = new Employee(3, "Mani", 21, 900000.00);
		Employee emp4 = new Employee(4, "Varun", 22, 700000.00);

		Employee[] empArr = new Employee[4];// 0 1 2 3

		empArr[0] = emp1;
		empArr[1] = emp2;
		empArr[2] = emp3;
		empArr[3] = emp4;

		for (int i = 0; i < empArr.length; i++) {
			System.out.println(empArr[i]);//Addresses of the object
		}
	}
}
