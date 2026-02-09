package com.operators;

//<< >> >>>
public class TestOpDemo8 {

	public static void main(String[] args) {
		int a = 123;
		int b = 3;

		System.out.println(a << b);// --> a* 2^b --> 576
		System.out.println(a >> b);// --> a/2^b --> 9
		System.out.println(a >>> b);//
	}
}
