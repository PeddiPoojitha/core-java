package com.Collection;

import java.util.ArrayList;
import java.util.Iterator;

public class Example {

	public static void main(String[] args) {
		ArrayList<Integer>li=new ArrayList<Integer>();
		li.add(1);
		li.add(2);
		li.add(3);
		li.add(4);
		li.add(6);
		System.out.println(li);
		Iterator<Integer>list=li.iterator();
		while(list.hasNext()) {
			int num=list.next();
			if(num%2==0) {
				list.remove();
			}
			
		}
		System.out.println("even numbers:"+li);

	}

}
