package com.queue;

import java.util.ArrayList;
import java.util.Arrays;

public class Example4 {

	public static void main(String[] args) {
//		String str= "hai how are you";
//		String str1="";
//		ArrayList<Character>st=new ArrayList<Character>();
//		for(int i=0;i<str.length();i++) {
//			char ch=str.charAt(i);
//			if(!st.contains(ch)) {
//				st.add(ch);
//			str1+=ch;
//		
//				
//			}			
//		}
//		System.out.println(str1);
//		System.out.println(st);
		
		String str="hai how are you";
		StringBuilder sb=new StringBuilder("");
		for(int i=0;i<str.length();i++) {
			if(sb.indexOf(str.charAt(i)+"")==-1) {
				sb.append(str.charAt(i));
				
			}
		}
		String result = sb.toString();
		char[] ch=result.toCharArray();
		System.out.println(Arrays.toString(ch));
		
		
		
	}

}
