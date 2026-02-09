package com.stringhandling01;

public class TestStrDemo25 {

	public static void main(String[] args) {
		StringBuffer sb = new StringBuffer();
		sb.ensureCapacity(100);
		System.out.println(sb.capacity());//100

		System.out.println("********************************");
		StringBuffer sb1 = new StringBuffer("Java");
		System.out.println(sb1.capacity());// 20

		StringBuffer sb2 = new StringBuffer();
		sb2.append("JavaJavaJavaJavaJ");
		sb2.append("JavaJavaJavaJavaJJ");
		System.out.println(sb2.capacity());// 70

		StringBuffer sb3 = new StringBuffer("Java");//20
		sb3.append("JavaJavaJavaJavaJavaJ");
		System.out.println(sb3.capacity());//
	}

}
