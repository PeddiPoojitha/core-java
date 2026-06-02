package com.Strings;

public class Example1 {

	public static void main(String[] args) {
		String str="ABCDEFtt";
		for(int i=0;i<str.length();i++) {
			for(int j=i+1;j<str.length();j++) {
//				System.out.println(str.substring(i,j));
				String st=str.substring(i,j);
				if(st.length()==4) {
					System.out.println(st);
					
				}
			}
		}

	}

}
