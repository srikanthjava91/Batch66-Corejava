package com.fileio;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Employee implements Serializable {

	static final long serialVersionUID = 1L;
	String username = "Srikanth";
	transient String password = "Javaissimple";
}

public class TestFileIODemo7 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method strated !!");

		// The below process is called Serialization
		Employee emp1 = new Employee();
		FileOutputStream fos = new FileOutputStream("C:\\Users\\srknt\\Srikanth Java\\test\\Srikanth.ser");
		try (ObjectOutputStream oos = new ObjectOutputStream(fos)) {
			oos.writeObject(emp1);
		}
		System.out.println("main method ended");

	}

}
