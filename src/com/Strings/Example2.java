package com.Strings;

public class Example2 {

	public static void main(String[] args) {
		String[] arr= {"Flower","Flow","Floor","Float","Flex"};
		String shortest=arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i].length()<shortest.length()) {
				shortest=arr[i];
			}
		}
//		System.out.println(shortest);
		for(int i=0;i<shortest.length();i++) {
			int count=0;
			String prefix="";
			for(int j=0;j<arr.length;j++) {
				if(arr[j].charAt(i)== shortest.charAt(i)) {
					count++;
					
				}
				
			}
			if(count==arr.length) {
				prefix=prefix+shortest.charAt(i);
			}
			else {
				break;
			}
			System.out.println(prefix);
			
		}
		
	}

}
