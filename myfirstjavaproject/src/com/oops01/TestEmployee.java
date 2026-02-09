package com.oops01;

public class TestEmployee {

	public static void main(String[] args) {
		Employee emp1 = new Employee();

		System.out.println("*********************");
		emp1.setEid(18);
		emp1.setEname("Virat");
		emp1.setSalary(1000000.00);
		System.out.println(emp1.getEid());// 0
		System.out.println(emp1.getEname());// null
		System.out.println(emp1.getSalary());// 0.0
		System.out.println("*********************");
		Employee emp2 = new Employee();
		emp2.setEid(45);
		emp2.setEname("Rohit");
		emp2.setSalary(2000000.00);
		System.out.println(emp2.getEid());// 0
		System.out.println(emp2.getEname());// null
		System.out.println(emp2.getSalary());// 0.0

//		emp1.eid = 345;
//		emp1.ename = "Suresh";
//		System.out.println(emp1.eid);
//		System.out.println(emp1.ename);
	}
}
