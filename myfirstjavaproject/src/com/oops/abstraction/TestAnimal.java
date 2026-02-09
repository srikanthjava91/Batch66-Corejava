package com.oops.abstraction;

import java.util.ArrayList;
import java.util.List;

public class TestAnimal {

	public static void main(String[] args) {
		System.out.println("Welcome to Animal Park !!");

//		List<Integer> l = new ArrayList<>();
//		l.add(100);

		System.out.println(Animal.ORG_ID);
		System.out.println(Animal.ORG_NAME);

		System.out.println("Dog Related info ***************");
		// Child object, we are storing it into parent interface reference
		// this process will consider as abstraction with up-casting.
		Animal d = new Dog();
		d.sound();
		d.eat();
		d.walk();
		d.sleep();
		d.run();

		// This static method of interface Animal can only be accessed as Animal.breath
//		d.breath();
		Animal.breath();

		System.out.println();
		System.out.println("Cat related info ************");
		Animal c = new Cat();
		c.sound();
		c.walk();
		c.eat();
		c.sleep();
		c.run();
		Animal.breath();

		System.out.println();
		System.out.println("Monkey related info **************");
		Animal m = new Monkey();
		m.sound();
		m.walk();
		m.eat();
		m.sleep();
		m.run();
		Animal.breath();

	}

}
