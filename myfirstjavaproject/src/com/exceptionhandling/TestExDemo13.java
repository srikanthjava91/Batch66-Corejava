package com.exceptionhandling;

import java.io.FileReader;
import java.io.IOException;

public class TestExDemo13 {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		try (FileReader fr = new FileReader("C:\\Users\\srknt\\Srikanth Java\\test\\Srikanth.txt")) {
			int i = fr.read();

			while (i != -1) {
				System.out.print((char) i);
				Thread.sleep(500);
				i = fr.read();
			}
		}
	}
}
