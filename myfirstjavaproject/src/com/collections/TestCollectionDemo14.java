package com.collections;

import java.util.HashSet;
import java.util.Set;

class Student {
	int id;
	String name;

	public Student(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + "]";
	}

	@Override
	public int hashCode() {
		return id + name.hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;

		if (obj == null || getClass() != obj.getClass())
			return false;

		Student other = (Student) obj;
		return id == other.id && name.equals(other.name);
	}

}

public class TestCollectionDemo14 {

	public static void main(String[] args) {

		Student s1 = new Student(1, "Srikanth");
		Student s2 = new Student(1, "Srikanth");

		Set<Student> s = new HashSet<>();
		s.add(s1);
		s.add(s2);

		System.out.println(s);

	}

}
