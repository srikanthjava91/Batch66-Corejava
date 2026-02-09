package com.javaintro;

//Note : 
//1)In static area, we cannot access instance data members directly.
//If we want to access instance data in static area, 
//we must need "to create an Object" in java.

//2)JVM can provide default values for static & instance data also.

//3) Whenever the data is same or(not changing) for all the objects then we can give 
//static for those variables.

//4) Whenever the data is changing from object to object then we can give 
//instance for those variables. 

 class Cricketer {
	// Declaration
	// instance variables or non-static
	int jerseyNo;
	String cricketerName;

	// static variables
	static int countryID;
	static String countryName;

	public static void main(String[] args) {

		System.out.println("main method started !");
		System.out.println("Welcome to Indian Cricket Team !!");

		System.out.println("Object1 info *********");
		// Creating an object to access instance data.
		Cricketer dh = new Cricketer();

//		// Initialization or assigning the data
		countryID = 91;
		countryName = "India";

		dh.jerseyNo = 7;
		dh.cricketerName = "MSD";

		// Accessing the static data
		System.out.println("Country ID : " + countryID);// 0 --> 91
		System.out.println("Country Name : " + countryName);// null --> India

		// Cannot make a static reference to the non-static field jerseyNo
		System.out.println("Jersey Number : " + dh.jerseyNo);// 0
		// Cannot make a static reference to the non-static field cricketerName
		System.out.println("Name of the Crickter : " + dh.cricketerName);// null

		System.out.println("Object2 info *********");
		Cricketer vi = new Cricketer();
		vi.jerseyNo = 18;
		vi.cricketerName = "Virat Kohli";
		System.out.println("Country ID : " + countryID);// 0 --> 91
		System.out.println("Country Name  : " + countryName);// null --> India
		System.out.println("Jersey Number : " + vi.jerseyNo);// 0
		System.out.println("Name of the Crickter : " + vi.cricketerName);// null

		System.out.println("Object3 info *********");
		Cricketer ro = new Cricketer();
		ro.jerseyNo = 45;
		ro.cricketerName = "Rohit Sharma";
		System.out.println("Country ID : " + countryID);// 0 --> 91
		System.out.println("Country Name  : " + countryName);// null --> India
		System.out.println("Jersey Number : " + ro.jerseyNo);// 0
		System.out.println("Name of the Crickter : " + ro.cricketerName);// null

		System.out.println("Object4 info *********");
		Cricketer j = new Cricketer();
		countryID = 92;
		countryName = "Bharath";
		j.jerseyNo = 8;
		j.cricketerName = "Jadeja";
		System.out.println("Country ID : " + countryID);// 92
		System.out.println("Country Name  : " + countryName);// Bharath
		System.out.println("Jersey Number : " + j.jerseyNo);// 8
		System.out.println("Name of the Crickter : " + j.cricketerName);// Jadeja

		System.out.println("Object5 info *********");
		Cricketer kl = new Cricketer();
		kl.jerseyNo = 1;
		kl.cricketerName = "K L rahul";
		System.out.println("Country ID : " + countryID);
		System.out.println("Country Name  : " + countryName);
		System.out.println("Jersey Number : " + kl.jerseyNo);
		System.out.println("Name of the Crickter : " + kl.cricketerName);

		System.out.println("Object6 info *********");
		Cricketer gi = new Cricketer();
		gi.jerseyNo = 77;
		gi.cricketerName = "Gill";
		System.out.println("Country ID : " + countryID);
		System.out.println("Country Name  : " + countryName);
		System.out.println("Jersey Number : " + gi.jerseyNo);
		System.out.println("Name of the Crickter : " + gi.cricketerName);

	}

}
