package com.enums;

public class SignalTest {
	public static void main(String[] args) {
		System.out.println("main method strated");

		TrafficLight signal = TrafficLight.RED;

		TrafficLight[] lights = TrafficLight.values();
		for (TrafficLight light : lights) {
			System.out.println(light);
		}

		System.out.println("********************");
		switch (signal) {
		case RED -> System.out.println("STOP");
		case YELLOW -> System.out.println("READY");
		case GREEN -> System.out.println("GO");
		}
	}
}
