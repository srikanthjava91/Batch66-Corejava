package com.langfundamentals.constructors;

class Animal {
	String type;

	// Parent class constructor
	Animal(String type) {
		this.type = type;
		System.out.println("Animal constructor called: " + type);
	}
}

class Dog extends Animal {
	String breed;

	// Child constructor calls parent constructor using super()
	Dog(String type, String breed) {
		super(type); // calls Animal(String type)
		this.breed = breed;
		System.out.println("Dog constructor called: " + breed);
	}
}

public class TestConstructorChainingDemo4 {
	public static void main(String[] args) {
		System.out.println("main method started ");
		Dog d = new Dog("Mammal", "German Shepherd");
	}
}
