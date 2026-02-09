package com.langfundamentals;

import java.lang.System;
import java.util.Scanner;

public strictfp class TestIdentifiersDemo_1 {

	int id_1$;
	String $name_1;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		TestIdentifiersDemo_1 t1 = new TestIdentifiersDemo_1();
		System.out.println(t1.id_1$);// 0
		System.out.println(t1.$name_1);// null
		t1.method_1();// Hello method1 called !
	}

	void method_1() {
		System.out.println("Hello method1 called !");
	}
}
