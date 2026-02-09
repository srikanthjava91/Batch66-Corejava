package com.oops.abstraction;

public abstract interface Animal {

//	In interface, all variables are public static & final by default
//	CE : the blank final field orgName may not have been initialized
	public static final int ORG_ID = 101;
	public static final String ORG_NAME = "Vcube";

	// Abstract methods do not specify a body
	// By default, all method in interfaces are public & abstract
	public abstract void sound();

	void walk();

	void eat();

//	 Default methods are allowed only in interfaces.
//	Default methods introduced to achieve backward compatibility : 
//	What is backward compatibility : If something has changed in interfaces, 
//	instead of implementing with all the classes, we can use default methods directly with our classes.
//	Note : Yes Default methods we can override. In interface can have any number of default methods.
	public default void sleep() {
		System.out.println("Every animal can sleep !");

		hello();
	}

	public default void run() {
		System.out.println("Every animal can run !");

		hello();
	}

	private void hello() {
		System.out.println("Hello ");
		System.out.println("Hello ");
		System.out.println("Hello ");
		System.out.println("Hello ");
		System.out.println("Hello ");
		System.out.println("Hello ");
	}

	// static methods are introducing to provide constant behavior for all the
	// classes.
	// static method we cannot override.
	// static methods we can access only by using interface name.
	public static void breath() {
		System.out.println("Breath is mandate process for every animal !");
	}

//	private methods are helping to avoid the duplication from default methods and providing the re-usability.
//	If we use default methods instead of it, the default methods are available all the places, 
//	so the methods should not available outside of the interfaces or classes we should make them as private.
	public static void main(String[] args) {
		System.out.println("main methdo started from interface Animal ");
		breath();
	}

}
