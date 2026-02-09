package com.oops.abstraction;

public class Dog implements Animal {

	@Override
	public void sound() {
		System.out.println("Dog barks !!");
	}

	@Override
	public void walk() {
		System.out.println("Dog can walk and also run like anything !");

	}

	@Override
	public void eat() {
		System.out.println("Dog can eat Meat or anything !!");
	}

	@Override
	public void sleep() {
		System.out.println("Dog can sleep morning time and helps to protect our street at nights");
	}

}
