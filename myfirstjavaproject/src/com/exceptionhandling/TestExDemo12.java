package com.exceptionhandling;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class TestExDemo12 {

	public static void main(String[] args) {

		System.out.println("main method started !!");

		File f = new File("C:\\Users\\srknt\\Srikanth Java\\test\\Srikanth.txt");

		try {
			// Unhandled exception type FileNotFoundException
			FileReader fr = new FileReader(f);

			try {
				int i = fr.read();
				while (i != -1) {
					System.out.print((char)i);
					i = fr.read();

					try {
						Thread.sleep(500);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}

			} catch (IOException e) {
				e.printStackTrace();
			}

		} catch (FileNotFoundException fn) {
			System.out.println(fn.toString());
		}

	}

}
