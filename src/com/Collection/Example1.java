package com.Collection;

import java.util.Enumeration;
import java.util.Vector;

public class Example1 {

	public static void main(String[] args) {
		Vector<String>li=new Vector<String>();
		li.add("Sreya");
		li.add("Poojitha");
		li.add("Likitha");
		li.add("Laxmi");
		li.add("Kavya");
		System.out.println(li);
		Enumeration<String>list=li.elements();
		while(list.hasMoreElements()) {
			String str=list.nextElement();
			System.out.println(str);

		}
		
	}

}
