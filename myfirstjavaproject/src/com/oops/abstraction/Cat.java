package com.oops.abstraction;

public class Cat implements Animal {

	@Override
	public void sound() {
		System.out.println("Cat sounds like Meow meow !!");
	}

	@Override
	public void walk() {
		System.out.println("cat can walk like cat walk !");
	}

	@Override
	public void eat() {
		System.out.println("Cat can eat rat !!");
	}
	
//	public static void breath() {
//		System.out.println("Breath is mandate process for every animal !");
//	}

}
