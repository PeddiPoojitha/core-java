package Patterns;
import java.util.*;

public class Example4 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the value");
		int n=sc.nextInt();
		int count=0;
		int max_count=0;
		int value=-1;
		int[] arr=new int[n];
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
			for(int j=0;j<arr.length;j++) {
				if(arr[i]==arr[j]) {
					count+=1;
				}
			}
			if(max_count<count) {
				max_count=count;
				arr[i]=value;
				
			}
			
		}
		System.out.println(max_count);
		
		
		
		
		sc.close();	
	}

}
