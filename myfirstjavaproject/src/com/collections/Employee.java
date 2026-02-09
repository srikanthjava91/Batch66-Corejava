package com.collections;

public class Employee {

	int eid;
	String ename;
	double salary;
	int age;

	@Override
	public String toString() {
		return "Employee [eid=" + eid + ", ename=" + ename + ", salary=" + salary + ", age=" + age + "]";
	}

	public Employee(int eid, String ename, double salary, int age) {
		super();
		this.eid = eid;
		this.ename = ename;
		this.salary = salary;
		this.age = age;
	}
}
