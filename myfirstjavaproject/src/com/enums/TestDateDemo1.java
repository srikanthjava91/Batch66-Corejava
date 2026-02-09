package com.enums;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TestDateDemo1 {
	static final String OLD_FORMAT = "dd/MM/yyyy";
	static final String NEW_FORMAT = "yyyy-MM-dd";

	public static void main(String[] args) throws ParseException {
		System.out.println("main method started ");

		// Current date and time
		Date todaysDate = new Date();
		System.out.println("Current Date: " + todaysDate);

		// Create a specific date using milliseconds since epoch (Jan 1, 1970)
		Date past = new Date(0); // epoch start time
		System.out.println("Epoch Date: " + past);
//
		long start = System.currentTimeMillis();
		System.out.println(start);
		Date date = new Date(1745836344357699L);
		Date date1 = new Date();
		System.out.println("Date : " + date);
		System.out.println("Date 1 : " + date1);

//		String s = "123";
//		long s1 = Long.parseLong(s);
//		System.out.println(s1 + 10);
//
		String oldDateString = "12/08/2024";
		String newDateString;
		SimpleDateFormat sdf = new SimpleDateFormat(OLD_FORMAT);
		// String to Date
		Date d = sdf.parse(oldDateString);// text to Date - parse 12/08/2024
//
		sdf.applyPattern(NEW_FORMAT);
		newDateString = sdf.format(d);// Date to text - format 2024 - 08 -12
		System.out.println("old Date : " + oldDateString);
		System.out.println("new Date : " + newDateString);
	}
}
