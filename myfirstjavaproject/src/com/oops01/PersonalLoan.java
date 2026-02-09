package com.oops01;

import java.io.IOError;
import java.io.IOException;

//Child or Sub or Derived 
public class PersonalLoan extends Loan {

	void personalDocInfo() {
		System.out.println("All documents have been submitted successfully !!");
	}

	private void welcome() {
		System.out.println("Welcome to Personal Loan Banking !");
	}

	//Exception IOException is not compatible with throws clause in Loan.hello(String)
	static String hello(String msg) throws IOException {
		return "Hello personal Loan ";
	}

	@Override
	public Double getROI() {
		return 8.5;
	}

	public static void main(String[] args) {
		System.out.println("Welocme to Vcube Personal Loan Banking !! ");

		// Scenarios : In Java to access data members, we have 4 scenarios

//		Scenario 1: Child object child reference: 
//		We can call both Parent and child class functionalities 
		PersonalLoan pl = new PersonalLoan();

//		Scenario 2: Parent object & Parent reference.
//		we can call only Parent class functionalities.
		Loan l1 = new Loan();
//		l1.personalDocInfo();//The method personalDocInfo() is undefined for the type Loan

//		Note : In Java, We can Store Child Objects into Parent reference types.
//		Here, The parent can be a class or interface and this process we can consider as 
//		"Up-casting."
//		What is use of Up-Casting : 1) DMD 2) Abstraction 

//		Scenario 3: Child Object & parent reference 
//		we can call, Only Parent class functionalities but we cannot call child class functionalities.
//		Then what is the use of it ..? 
//		Whenever the child class override parent class functionalities 
//		then we can execute child class functionalities but we cannot call 
//		child class direct methods is the concept of "Dynamic method dispatching"
		System.out.println("********************");
		Loan l2 = new PersonalLoan();
		System.out.println(l2.getROI());
		System.out.println("********************");

//		Scenario 4: Parent Object & Child Reference is not possible 
//		Down-casting is not possible in Java directly.
//		Type mismatch: cannot convert from Loan to PersonalLoan
//		Down-casting is possible with Explicit type casting namesake but when you call the methods
//		we will get ClassCastException.
		PersonalLoan pl2 = (PersonalLoan) new Loan();
		pl2.personalDocInfo();

//		this is possible, 
//		Because every java class extends Object class implicitly
		Object obj = new Loan();

		double salary = pl.getCustomerSalaryInfo();
		int age = pl.getAgeInfo();
		int cibil = pl.getcibilScore();
		boolean isValidCustomer = pl.validateAadharAndPhoneAndPAnDetails();

		if (salary >= 1500000.00 && age >= 27 && cibil >= 750 && isValidCustomer) {
			System.out.println("Congratulations !!! Your loan got approved ");
			System.out.println("The Loan Rate of Interest is : " + pl.getROI());
			System.out.println("Enter your address details for furthur process ");

			String address = pl.getAddressDetails();
			System.out.println("Entered address details are : Verify once  :  " + address);
			pl.personalDocInfo();
		} else {
			System.out.println("Sorry !! your loan got rejected !! try later ");
		}

	}
}
