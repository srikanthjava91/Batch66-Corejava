package com.fileio;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class TestFileIODemo8 {

	public static void main(String[] args) throws IOException, ClassNotFoundException {

		FileInputStream fis = new FileInputStream("C:\\Users\\srknt\\Srikanth Java\\test\\Srikanth.ser");
		try (ObjectInputStream ois = new ObjectInputStream(fis)) {
			Employee obj = (Employee) ois.readObject();

			System.out.println(obj.username);
			System.out.println(obj.password);
		}

	}

}
