package com.queue;

import java.util.PriorityQueue;

public class Example1 {

	public static void main(String[] args) {
		PriorityQueue<Integer>p=new PriorityQueue<>();
		p.add(20);
		p.add(3);
		p.add(46);
		p.add(6);
		p.peek();
		p.offer(28);
		System.out.println(p);

	}

}
