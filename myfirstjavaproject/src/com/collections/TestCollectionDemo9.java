package com.collections;

import java.util.Enumeration;
import java.util.Vector;

public class TestCollectionDemo9 {

	public static void main(String[] args) {

		Vector<Integer> v1 = new Vector<>();
		v1.addElement(60);
		v1.addElement(40);
		v1.addElement(50);
		v1.addElement(30);
		v1.addElement(10);
		v1.addElement(20);
		v1.addElement(80);
		v1.addElement(60);
		v1.addElement(40);
		v1.addElement(50);
		v1.addElement(30);
		v1.addElement(10);
		v1.addElement(20);
		v1.addElement(80);

		Enumeration<Integer> en = v1.elements();
		while (en.hasMoreElements()) {
			System.out.println(en.nextElement());
		}
	}
}
