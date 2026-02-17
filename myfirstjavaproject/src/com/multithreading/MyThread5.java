package com.multithreading;

public class MyThread5 extends Thread {

	@Override
	public void run() {
		for (int i = 0; i <= 5; i++) {
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				System.err.println("Thread is interrupted !!");
				System.err.println(e.toString());
			}
			System.out.println("child :" + i);
		}
	}

	public static void main(String[] args) {
		System.out.println("main method started ");

		MyThread5 m1 = new MyThread5();
		m1.start();
		m1.interrupt();

	}

}
