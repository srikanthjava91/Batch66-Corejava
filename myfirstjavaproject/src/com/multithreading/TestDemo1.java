package com.multithreading;

public class TestDemo1 extends Thread {

	@Override
	public void run() {
		System.out.println(Thread.currentThread());
		System.out.println("welcome method called ");
		System.out.println("welcome method called ");
		System.out.println("welcome method called ");
		
	}

	public static void main(String[] args) {

		TestDemo1 t1 = new TestDemo1();
		t1.start();

		System.out.println("main method started !");
		System.out.println("main method started !");
		System.out.println("main method started !");

		System.out.println(Thread.currentThread());

		System.out.println("main method ended !");

	}
}
