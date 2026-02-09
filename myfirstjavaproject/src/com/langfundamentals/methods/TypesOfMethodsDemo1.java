package com.langfundamentals.methods;

//1) No return type +  no arguments.
public class TypesOfMethodsDemo1 {

	public static void main(String[] args) {
		System.out.println("main method started !!");

//		 Calling the static method directly or with class name
		TypesOfMethodsDemo1.show();

//		Cannot make a static reference to the non-static method hello() from the type TypesOfMethodsDemo1
//		hello();

		// If we want to call instance methods in static area, we must need to create an
		// object.
		TypesOfMethodsDemo1 t1 = new TypesOfMethodsDemo1();
		t1.hello();

	}

	// instance method
	void hello() {
		System.out.println("Hello guys, Good Morning, Don't come late from Monday");
	}

	static void show() {
		System.out.println("Show your ID card while attending SQL class !!");
	}

}
