package com.multithreading;

class AudioThread extends Thread {
	@Override
	public void run() {
		System.out.println("Audio Thread started ");
		System.out.println(Thread.currentThread());
		for (int i = 0; i <= 20; i++) {
			System.out.println("Audio : " + i);
		}

		System.out.println("Audio Thread ended ");
	}
}

class VideoThread extends Thread {
	@Override
	public void run() {
		System.out.println("Video Thread started ");
		System.out.println(Thread.currentThread());

		for (int i = 0; i <= 20; i++) {
			System.out.println("Video : " + i);
		}

		System.out.println("Video Thread ended ");
	}

}

class TimerThread extends Thread {
	@Override
	public void run() {
		System.out.println("Timer Thread started ");
		System.out.println(Thread.currentThread());

		for (int i = 0; i <= 20; i++) {
			System.out.println("TImer : " + i);
		}

		System.out.println("Timer Thread ended ");
	}

}

public class TestVLCDemo {

	public static void main(String[] args) {

		AudioThread at = new AudioThread();
		VideoThread vt = new VideoThread();
		TimerThread tt = new TimerThread();

		at.start();
		vt.start();
		tt.start();

	}

}
