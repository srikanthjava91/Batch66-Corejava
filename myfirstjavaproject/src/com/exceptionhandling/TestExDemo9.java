package com.exceptionhandling;

import java.io.File;
import java.io.IOException;

public class TestExDemo9 {

	public static void main(String[] args) throws IOException, ArithmeticException{
		System.out.println("main method started ");

		File f = new File("C:\\Users\\srknt\\Srikanth Java\\test\\Srikanth.doc");
		
		System.out.println(10/0);

		// Unhandled exception type IOException
		f.createNewFile();

		System.out.println("main method ended ");
	}
	
}
