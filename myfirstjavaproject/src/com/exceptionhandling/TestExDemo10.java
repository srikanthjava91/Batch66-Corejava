package com.exceptionhandling;

public class TestExDemo10 {

	public static void main(String[] args) {

		try {
			System.out.println("in try !!");

			String s = "Srikanh";
			System.out.println(s.charAt(10));

			System.out.println("Hello ");
		}

		catch (NullPointerException ne) {
			System.err.println("In catch of NE");
		} catch (Exception e) {
			System.err.println("In catch of Ex");
		} catch (Throwable e) {
			System.err.println("In catch of Thr");
		}

		finally {
			System.out.println("In finally ");
		}

	}

}
