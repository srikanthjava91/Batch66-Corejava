package com.oops01;

public class HomeLoan extends Loan{

	public static void main(String[] args) {
		System.out.println("Welocme to Vcube Home Loan Banking !! ");

		LoanIn pl = new HomeLoan();

		double salary = pl.getCustomerSalaryInfo();
		int age = pl.getAgeInfo();
		int cibil = pl.getcibilScore();
		boolean isValidCustomer = pl.validateAadharAndPhoneAndPAnDetails();

		if (salary >= 1000000.00 && age >= 27 && cibil >= 730 && isValidCustomer) {
			System.out.println("Congratulations !!! Your Home loan got approved ");
			System.out.println("The Loan Rate of Interest is : " + pl.getROI());
			System.out.println("Enter your address details for furthur process ");

			String address = pl.getAddressDetails();
			System.out.println("Entered address details are : Verify once  :  " + address);

		} else {
			System.out.println("Sorry !! your loan got rejected !! try later ");
		}
	}

}
