package com.logicalstatements;

import java.util.Scanner;

//nested if else 
//WAP for very small console based matrimonyal app..?
public class TestLSDemo5 {

	public static void main(String[] args) {
		System.out.println("Welcome to Vcube Matrimonial !!");
		Scanner sc = new Scanner(System.in);
		System.out.println("Can you please enter your name !!");
		String name = sc.nextLine();
		System.out.println("Hello Mr." + name);

		System.out.println("Can you please enter your salary ");
		double salary = sc.nextDouble();

		System.out.println("Enter your assets !!");
		double propertyInfo = sc.nextDouble();

		if (salary >= 1500000.00 || propertyInfo >= 50000000.00) {
			System.out.println("OH ok!! Good to know !");

			System.out.println("Enter your age : ");
			int age = sc.nextInt();
			if (age < 27 && age > 22) {
				System.out.println("Okay !! Fine to proceed ");
				System.out.println("Enter Height ");
				float height = sc.nextFloat();

				System.out.println("Enter your weight :");
				double weight = sc.nextDouble();

				if ((height >= 5.5 && height <= 6.0) && (weight <= 72 && weight >= 65)) {
					System.out.println("Okay !! We are almost to say okat let me confirm below details !");

					System.out.println("Do you smoke or Drink ?");
					boolean status = sc.nextBoolean();

					if (!status) {
						System.out.println("Happy to Listen Still we need more info !!!");

						System.out.println("Enter your sibling status :");
						boolean sibStatus = sc.nextBoolean();

						if (!sibStatus) {
							System.out.println("Actually, Your profile 10th profile we will come back after 2 months ");
						} else {
							System.out.println("OmG ");
						}

					} else {
						System.out.println("Sorry to proceed !!");
					}

				} else {
					System.out.println("You must need to join Gym or you are not healthy !");
				}

			} else {
				System.out.println("You age is not matching with our criteria");
			}

		} else {
			System.out.println("Sorry !! You can leave for th day !!");
		}

	}

}
