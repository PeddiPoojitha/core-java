package com.Collection;

import java.util.ArrayList;
import java.util.ListIterator;

public class Example3 {

	public static void main(String[] args) {
		ArrayList<String>li=new ArrayList<String>();
		li.add("Java");
		li.add("Python");
		li.add("SpringBoot");
		li.add("Data science");
		li.add("React");
//		System.out.println(li);
		ListIterator<String>course=li.listIterator();
		System.out.println("forward direction:");
		while(course.hasNext()) {
			System.out.println(course.next());
		}
		System.out.println("******************************");
		System.out.println("backward direction:");
		while(course.hasPrevious()) {
			System.out.println(course.previous());
		}
	
	}
		

}
