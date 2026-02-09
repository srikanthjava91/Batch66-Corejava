package com.exceptionhandling;


//1) Whenever the class extends Runtime-Exception then the class is Unchecked Exception.
//2) Whenever the class extends Exception then the class is Checked Exception.
//3) Whenever the class extends Throwable then the class is Checked Exception.
public class YashwanthException extends Exception{

	YashwanthException(String s){
		super(s);
	}
	
}
