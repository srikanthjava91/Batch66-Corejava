package com.fileio;

import java.io.FileReader;
import java.io.IOException;

public class TestFileIODemo4 {

	public static void main(String[] args) throws IOException, InterruptedException {
		System.out.println("main method started ");

		FileReader fr = new FileReader("C:\\Users\\srknt\\Srikanth Java\\test1\\sri5\\test2.txt");
		int i = fr.read();// Reads a single character.
		while (i != -1) {
			Thread.sleep(100);
			System.out.print((char) i);
			i = fr.read();
		}
	}
}
