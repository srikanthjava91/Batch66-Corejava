package com.exceptionhandling;

import java.io.File;
import java.io.IOException;

public class TestExDemo14 {

	void hello() throws IOException {
		File f = new File("C:\\Users\\srknt\\Srikanth Java\\test\\Srikanth1.txt");
		f.createNewFile();
	}

	public static void main(String[] args) throws IOException {
		System.out.println("main method strated ");
		TestExDemo14 t = new TestExDemo14();
		t.hello();

		System.out.println("main method ended ");

	}

}
