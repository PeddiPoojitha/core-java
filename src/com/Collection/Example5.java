package com.Collection;

import java.util.LinkedList;
import java.util.ListIterator;


public class Example5 {

	public static void main(String[] args) {
		LinkedList<String>li=new LinkedList<String>();
		li.add("java");
		li.add("javascript");
		li.add("python");
		li.add("java");
		ListIterator<String>ele=li.listIterator();
		while(ele.hasNext()) {
			System.out.println(ele.next());
			if(li.equals("java")) {
				ele.set("Advanced java");
				
			}
		}
		System.out.println(li);
		

	}

}
