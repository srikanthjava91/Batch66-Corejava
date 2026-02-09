package com.exceptionhandling;

public class TestExDemo11 {

	public static void main(String[] args) {
		System.out.println("main method strated ");

		try {
			System.out.println("in try1 ");

			try {
				System.out.println("in try2 ");
				System.out.println(10 / 0);
			} catch (NullPointerException e) {
				System.out.println("in catch2 ");
			} finally {
				System.out.println("in finally2");
			}

		} catch (Exception e) {
			System.out.println("in catch1");
			try {
				System.out.println("in try3 ");
				System.out.println(10 / 0);
			} catch (NullPointerException ex) {
				System.out.println("in catch3 ");
			} finally {
				System.out.println("in finally2");
			}
		} finally {
			System.out.println("in finally 1");
			try {
				System.out.println("in try3 ");
				System.out.println(10 / 0);
			} catch (NullPointerException ex) {
				System.out.println("in catch3 ");
			} finally {
				System.out.println("in finally2");
			}
		}

		System.out.println("main method ended ");

	}

}
