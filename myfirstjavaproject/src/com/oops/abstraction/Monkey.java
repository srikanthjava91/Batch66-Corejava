package com.oops.abstraction;

public class Monkey implements Animal {

	@Override
	public void sound() {
		System.out.println("kich kich quarak!!!");

	}

	@Override
	public void walk() {
		System.out.println("Monkey can walk and also jump like anything !");

	}

	@Override
	public void eat() {
		System.out.println("Mostly monkies can eat Banana's !");
	}
	
	@Override
	public void run() {
		System.out.println("Monkies not only runand also jumps.!!!");
	}

}
