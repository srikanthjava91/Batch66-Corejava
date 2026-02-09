package com.fileio;

import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class TestFileDemo6 {

	public static void main(String[] args) throws FileNotFoundException {
		System.out.println("main method started ");

		try (PrintWriter pw = new PrintWriter("C:\\Users\\srknt\\Srikanth Java\\test\\Hello.txt")) {
			pw.println(100);
			pw.println(false);
			pw.println("Srikanth");
			pw.println("Java");
			pw.println(5.9);
			pw.println(98676465.876);
			
			pw.flush();
		}

	}

}
