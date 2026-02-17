package com.multithreading;

public class MyThread3 extends Thread {

	@Override
	public void run() {
		System.out.println("run method called ");
		Thread.currentThread().setPriority(9);
		System.out.println(Thread.currentThread());
		for (int i = 0; i < 100; i++) {
			System.out.println("child : " + i);
		}
	}

	public static void main(String[] args) {
		System.out.println("main method strated");

		MyThread3 t = new MyThread3();
		t.start();
		Thread.currentThread().setPriority(1);
		System.out.println(Thread.currentThread());
		for (int i = 0; i < 100; i++) {
			System.out.println("main : " + i);
		}
		System.out.println("main method ended");
	}

}
