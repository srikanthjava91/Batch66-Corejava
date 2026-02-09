package com.arrays;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.collections.Mobile;

public class TestMobile {

	public static void main(String[] args) {

//		List<Integer> list = Arrays.asList(10, 20, 5, 6, 19, 16, 5, 3);
//		Collections.sort(list);
//		for (Integer l : list) {
//			System.out.println(l);
//		}

		Mobile m1 = new Mobile("Iphone", "15s", 50000.00);
		Mobile m2 = new Mobile("One Plus", "9R", 40000.00);
		Mobile m3 = new Mobile("Samsung", "S25", 70000.00);
		Mobile m4 = new Mobile("Redme", "10s", 20000.00);
		Mobile m5 = new Mobile("IQ", "Z7s", 15000.00);

		List<Mobile> mobileList = new ArrayList<>();
		mobileList.add(m1);
		mobileList.add(m2);
		mobileList.add(m3);
		mobileList.add(m4);
		mobileList.add(m5);

		Collections.sort(mobileList);
		
		for (Mobile m : mobileList) {
			System.out.println(m);
		}

	}
}
