package com.collections;

import java.util.Collections;
import java.util.PriorityQueue;

public class TestQueueDemo2 {

	public static void main(String[] args) {
//		PriorityQueue<Integer> pq = new PriorityQueue<>(); // Min Heap
		PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());// Max Heap
		pq.add(10);
		pq.add(5);
		pq.add(20);
		pq.add(2);
		pq.add(15);

		System.out.println(pq);
	}

}
