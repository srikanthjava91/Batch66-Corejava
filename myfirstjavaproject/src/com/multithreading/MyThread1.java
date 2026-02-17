package com.multithreading;

public class MyThread1 implements Runnable {

	public static void main(String[] args) {
		System.out.println("main method started ");

		MyThread1 m1 = new MyThread1();
		Thread t1 = new Thread(m1);
		t1.start();

		for (int i = 0; i <= 20; i++) {
			System.out.println("main : " + i);
		}

		System.out.println("main method ended ");
	}

	public void run(int a) {
		System.out.println("run method1 called ");
		System.out.println(Thread.currentThread());

		for (int i = 0; i <= 10; i++) {
			System.out.println("run1  :" + i);
		}
		System.out.println("run method1 ended ");
	}

	@Override
	public void run() {

		run(10);
		System.out.println("run method called ");
		System.out.println(Thread.currentThread());

		for (int i = 0; i <= 10; i++) {
			System.out.println("run  :" + i);
		}
		System.out.println("run method ended ");
	}

}
