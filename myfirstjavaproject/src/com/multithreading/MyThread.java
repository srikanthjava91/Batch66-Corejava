package com.multithreading;

public class MyThread extends Thread {

	@Override
	public void run() {
		System.out.println("show method called ");

		Thread.currentThread().setName("Chitti");
		System.out.println("show Name: " + Thread.currentThread().getName());
		for (int i = 0; i <= 10; i++) {
			System.out.println("show : " + i);
		}
		System.out.println("show method ended ");
	}

//	@Override
//	public void start() {
//		System.out.println("Hello ");
//	}

	public static void main(String[] args) {
		System.out.println("main method started ");
		System.out.println("main mName: " + Thread.currentThread().getName());

		MyThread m = new MyThread();
		m.start();
//		m.start();

		for (int i = 0; i <= 10; i++) {
			System.out.println("main : " + i);
		}
		System.out.println("main method ended ");
	}

}
