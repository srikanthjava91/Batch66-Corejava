package com.oops01;

import java.io.IOError;
import java.io.IOException;
import java.util.Scanner;

//Parent or Super or Base 
public class Loan implements LoanIn{

	static Scanner sc = new Scanner(System.in);

	public String getAddressDetails() {
		String address = "";

		System.out.println("Enter flat number : ");
		String flat = sc.next();

		System.out.println("Enter plot number : ");
		String plot = sc.next();

		System.out.println("Enter  Street name: ");
		String street = sc.next();

		System.out.println("Enter a City : ");
		String city = sc.next();

		System.out.println("Enter a PIN ");
		long pin = sc.nextLong();

		address = "Flat number :" + flat + ", Plot Info : " + plot + ", Street : " + street + ", City : " + city
				+ ", PIN : " + pin;

		return address;
	}

	public boolean validateAadharAndPhoneAndPAnDetails() {

		System.out.println("Enter Aadhar number: ");

		String aadhar = sc.next();

		System.out.println("ENter PAN number : ");
		String pan = sc.next();

		System.out.println("Enter phone number : ");
		String phone = sc.next();

		// phone number must be 10 digits
		String phoneRegax = "^[0-9]{10}$";

		// Aadhaar should be 12 digits
		String aadharRegex = "^[0-9]{12}$";

		// PAN format: 5 letters + 4 digits + 1 letter
		String panRegex = "^[A-Z]{5}[0-9]{4}[A-Z]{1}$";

		boolean isAadharValid = aadhar != null && aadhar.matches(aadharRegex);
		boolean isPanValid = pan != null && pan.matches(panRegex);
		boolean isPhoneValid = phoneRegax != null && phone.matches(phoneRegax);

		return isAadharValid && isPanValid & isPhoneValid;
	}
	
	private void welcome(){
		System.out.println("Welcome to Loan Banking !");
	}

	public Number getROI() {
		return 9.5;
	}

	 static Object hello(String msg) throws Exception{
		return "Hello Loan ";
	}

	public int getcibilScore() {
		System.out.println("Enter your cibil score !");
		int cibil = sc.nextInt();
		return cibil;
	}

	public int getAgeInfo() {
		System.out.println("Enter your age : ");
		int age = sc.nextInt();
		return age;
	}

	public double getCustomerSalaryInfo() {
		System.out.println("Sir, Can you please enter your Salary  ");
		double salary = sc.nextDouble();
		return salary;
	}

}
