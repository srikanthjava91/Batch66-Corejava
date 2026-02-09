package com.oops01;

//POJO : Plain Old Java Object
//DTO : Data Transfer Object
//Data Model
public class Employee {

	private int eid;
	private String ename;
	private double salary;

	static final double bonus = 50000.00;

	public int getEid() {
		return eid;
	}

	public void setEid(int eid) {
		this.eid = eid;
	}

	public String getEname() {
		return ename;
	}

	public void setEname(String ename) {
		this.ename = ename;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public static double getBonus() {
		return bonus;
	}

//	setters vs getters 
	
	

}
