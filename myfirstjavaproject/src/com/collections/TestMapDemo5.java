package com.collections;

import java.util.Map;
import java.util.WeakHashMap;

class Temp {

	@Override
	public String toString() {
		return "temp";
	}

	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize called !!");
	}
}

//HashMap is dominating Garbage Collector 
//Garbage collector is dominating WeakHashMap 
public class TestMapDemo5 {

	public static void main(String[] args) throws InterruptedException {
		
//		Map<Object, String> m = new HashMap<>();
		Map<Object, String> m = new WeakHashMap<>();

		Temp t = new Temp();

		m.put(t, "Ashok");
		System.out.println(m);
		Thread.sleep(5000);

		// Nullifying the Object
		t = null;
		System.gc();
		System.out.println(m);

	}

}
