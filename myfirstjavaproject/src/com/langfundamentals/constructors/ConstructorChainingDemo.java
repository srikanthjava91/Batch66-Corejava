package com.langfundamentals.constructors;

class Student1 {
	String name;
	int age;
	String course;

	// Constructor 1
	Student1() {
		this("Unknown", 0); // calls Constructor 2
		System.out.println("No arg constructor called");
	}

	// Constructor 2
	Student1(String name, int age) {
		this(name, age, "Java"); // calls Constructor 3
		System.out.println("Two-arg constructor called");
	}

	// Constructor 3
	Student1(String name, int age, String course) {
		this.name = name;
		this.age = age;
		this.course = course;
		System.out.println("Three-arg constructor called");
	}

	void show() {
		System.out.println("*******************************");
		System.out.println("Name of the Student : " + name);
		System.out.println("Age of the Student : " + age);
		System.out.println("Course of the Student : " + course);
	}

}

//Driver class 
public class ConstructorChainingDemo {
	public static void main(String[] args) {
		System.out.println("main method started ");
//		Student1 s1 = new Student1();
//		s1.show();

		Student1 s2 = new Student1("Noma", 22);
		s2.show();

	}
}
