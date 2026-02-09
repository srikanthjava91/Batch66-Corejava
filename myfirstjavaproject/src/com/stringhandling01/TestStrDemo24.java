package com.stringhandling01;

public class TestStrDemo24 {

	public static void main(String[] args) {
		System.out.println("main method started !");
		// Constructs a string buffer with no characters in it and an initial capacity
		// of 16 characters.
		StringBuffer sb = new StringBuffer("Srikanth");
		System.out.println(sb.capacity());// 16
		System.out.println(sb.delete(0, 3));// Kanth
		System.out.println(sb.reverse());//htanaK

		StringBuffer sb1 = new StringBuffer("Srikanth");
		System.out.println(sb1.capacity());// 24

		StringBuffer sb2 = new StringBuffer();
		sb2.append("Srikanth");
		System.out.println(sb2.capacity());// 16

		StringBuffer sb3 = new StringBuffer();
		sb3.append("SrikanthSrikanth");
		System.out.println(sb3.capacity());// 16

		StringBuffer sb4 = new StringBuffer();
		sb4.append("SrikanthSrikanthSrikanthSrikanthSrikanth");
		System.out.println(sb4.capacity());// 34

		StringBuffer sb5 = new StringBuffer();
		sb5.append("SrikanthSrikanthSrikanthSrikanthSrikanth");
		sb5.append("SrikanthSrikanthSrikanthSrikanthSrikanthSrikanth");
		sb5.append("S");
		System.out.println(sb5.capacity());// 82

	}

}
