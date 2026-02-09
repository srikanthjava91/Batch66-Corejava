package com.collections;

import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

public class TestQueueDemo1 {

	public static void main(String[] args) {

		Queue<Integer> q1 = new LinkedList<>();

//		true if the element was added to this queue, else false
		q1.offer(18);
		q1.offer(1);
		q1.offer(14);
		q1.offer(63);
		q1.offer(45);
		q1.offer(7);
		q1.offer(33);

		System.out.println(q1);
		System.out.println(q1.poll());// null if the Queue is empty
		System.out.println(q1.peek());// null if the Queue is empty
		System.out.println(q1);

		Deque<Integer> q = new LinkedList<>();

//		IllegalStateException - if the element cannot be added at this time due to capacity restrictions.
		q.add(10);
		q.add(30);
		q.add(20);
		q.add(50);
		q.add(40);
		q.add(70);
		q.add(60);

		System.out.println(q);
//		NoSuchElementException if the Queue is empty 
		System.out.println(q.remove());
//		NoSuchElementException if the Queue is empty 
		System.out.println(q.element());

		q.addFirst(120);
		q.addLast(140);
		q.removeFirst();
		q.removeLast();

		System.out.println(q);

	}

}
