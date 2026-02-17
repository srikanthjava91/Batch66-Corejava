package com.multithreading;

public class MyThread4 extends Thread {

	@Override
	public void run() {
		Thread.yield();
		for (int i = 0; i <= 5; i++) {
			System.out.println("child :" + i);
		}
	}

	public static void main(String[] args) {
		System.out.println("main method started ");
		MyThread4 m4 = new MyThread4();
//		m4.setDaemon(true);

		m4.start();

		System.out.println(m4.isDaemon());
		for (int i = 0; i <= 5; i++) {
			System.out.println("main :" + i);
		}
	}

}
