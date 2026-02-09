package com.collections;

import java.util.ArrayList;
import java.util.List;

public class TestEmployee {

	public static void main(String[] args) {

		Employee emp1 = new Employee(4, "Abhishek", 1000000.00, 27);
		Employee emp2 = new Employee(33, "Hardhik ", 2000000.00, 29);
		Employee emp3 = new Employee(1, "KL Rahul ", 3000000.00, 29);
		Employee emp4 = new Employee(18, "Virat ", 5000000.00, 36);
		Employee emp5 = new Employee(45, "Rohit ", 5000000.00, 37);

		List<Employee> empList = new ArrayList<>();
		empList.add(emp1);
		empList.add(emp2);
		empList.add(emp3);
		empList.add(emp4);
		empList.add(emp5);

		for (Employee emp : empList) {
			System.out.println(emp);
		}

	}

}
