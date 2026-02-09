package com.collections;

import java.util.Stack;

public class TestCollectionDemo10 {

	public static void main(String[] args) {

		Stack<String> names = new Stack<>();

//		names.push("J2SE");
//		names.push("J2EE");
//		names.push("Spring");
//		names.push("Spring Boot");
//		names.push("Micro Services");
//		names.push("DSA");
//		names.push("Advanced Java");
//		names.push("Struts");

		System.out.println(names.empty());// true
//		Removes the object at the top of this stack and 
//		returns that object as the value of this function.
		System.out.println(names.pop());

//		Looks at the object at the top of this stack without removing it from the stack.
		System.out.println(names.peek());// Advanced Java

//		Returns the 1-based position where an object is on this stack. 
//		If the object o occurs as an item in this stack, 
//		this method returns the distance from the top of the stack of the occurrence nearest the top of the stack; 
		System.out.println(names.search("DSA"));
		System.out.println(names);

	}

}
