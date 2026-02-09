package com.operators;

class Animal {

}

class Dog extends Animal {

}

public class TestOpDemo12 {

	public static void main(String[] args) {
		Dog d = new Dog();
		Animal a = new Animal();

		System.out.println(d instanceof Animal);
		System.out.println(d instanceof Dog);
		System.out.println(a instanceof Animal);
		System.out.println(a instanceof Dog);

	}

}
