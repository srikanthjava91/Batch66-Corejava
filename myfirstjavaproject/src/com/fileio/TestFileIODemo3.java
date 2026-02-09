package com.fileio;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class TestFileIODemo3 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started !!");

		File f = new File("C:\\Users\\srknt\\Srikanth Java\\test1\\sri5");
		f.mkdir();
		File f1 = new File(f, "Test1.txt");
		FileWriter fw = new FileWriter(f1, true);
		try (BufferedWriter bw = new BufferedWriter(fw)) {
			bw.write("Hello Good morning !!");
			bw.newLine();
			bw.write(65);// A
			bw.newLine();
			bw.write(100);// d
			bw.newLine();
			bw.write('A');// A

			bw.flush();
		}
	}
}
